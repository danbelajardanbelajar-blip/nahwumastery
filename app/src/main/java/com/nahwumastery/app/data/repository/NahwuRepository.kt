package com.nahwumastery.app.data.repository

import com.nahwumastery.app.data.content.NahwuContent
import com.nahwumastery.app.data.database.AppDatabase
import com.nahwumastery.app.data.database.entity.*
import com.nahwumastery.app.data.model.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.text.SimpleDateFormat
import java.util.*

class NahwuRepository(private val database: AppDatabase) {

    private val progressDao = database.progressDao()
    private val bookmarkDao = database.bookmarkDao()
    private val noteDao = database.noteDao()
    private val quizDao = database.quizDao()
    private val streakDao = database.studyStreakDao()

    // Content
    fun getAllLevels(): List<Level> = NahwuContent.getAllLevels()

    fun getLevelById(id: String): Level? = getAllLevels().find { it.id == id }

    fun getLessonById(lessonId: String): Lesson? {
        for (level in getAllLevels()) {
            val lesson = level.lessons.find { it.id == lessonId }
            if (lesson != null) return lesson
        }
        return null
    }

    fun searchLessons(query: String): List<Lesson> {
        val results = mutableListOf<Lesson>()
        val q = query.trim().lowercase()
        for (level in getAllLevels()) {
            for (lesson in level.lessons) {
                if (lesson.title.lowercase().contains(q) ||
                    lesson.titleAr.contains(q) ||
                    lesson.summary.lowercase().contains(q) ||
                    lesson.sections.any { it.content.lowercase().contains(q) }
                ) {
                    results.add(lesson)
                }
            }
        }
        return results
    }

    fun getAllBadges(): List<Badge> = NahwuContent.getAllBadges()

    // Progress
    fun getProgress(lessonId: String): Flow<UserProgressEntity?> = progressDao.getProgress(lessonId)

    fun getProgressByLevel(levelId: String): Flow<List<UserProgressEntity>> = progressDao.getProgressByLevel(levelId)

    fun getAllProgress(): Flow<List<UserProgressEntity>> = progressDao.getAllProgress()

    fun getCompletedCount(): Flow<Int> = progressDao.getCompletedCount()

    fun getCompletedCountByLevel(levelId: String): Flow<Int> = progressDao.getCompletedCountByLevel(levelId)

    suspend fun updateProgress(lessonId: String, levelId: String) {
        val existing = progressDao.getProgressOnce(lessonId)
        val now = System.currentTimeMillis()
        progressDao.upsertProgress(
            existing?.copy(lastAccessed = now)
                ?: UserProgressEntity(
                    lessonId = lessonId,
                    levelId = levelId,
                    lastAccessed = now
                )
        )
        recordStudyDay()
    }

    suspend fun markLessonCompleted(lessonId: String) {
        val existing = progressDao.getProgressOnce(lessonId)
        val now = System.currentTimeMillis()
        if (existing != null) {
            progressDao.upsertProgress(
                existing.copy(completed = true, lastAccessed = now)
            )
        } else {
            val levelId = getLessonById(lessonId)?.levelId ?: ""
            progressDao.upsertProgress(
                UserProgressEntity(
                    lessonId = lessonId,
                    levelId = levelId,
                    completed = true,
                    lastAccessed = now
                )
            )
        }
    }

    // Bookmarks
    fun getAllBookmarks(): Flow<List<BookmarkEntity>> = bookmarkDao.getAllBookmarks()

    fun isBookmarked(lessonId: String): Flow<Boolean> = bookmarkDao.isBookmarked(lessonId)

    suspend fun toggleBookmark(lessonId: String, levelId: String, title: String) {
        if (bookmarkDao.isBookmarkedOnce(lessonId)) {
            bookmarkDao.removeBookmark(lessonId)
        } else {
            bookmarkDao.addBookmark(BookmarkEntity(lessonId = lessonId, levelId = levelId, title = title))
        }
    }

    suspend fun addBookmark(lessonId: String, levelId: String, title: String) {
        bookmarkDao.addBookmark(BookmarkEntity(lessonId = lessonId, levelId = levelId, title = title))
    }

    suspend fun removeBookmark(lessonId: String) {
        bookmarkDao.removeBookmark(lessonId)
    }

    // Notes
    fun getNotesByLesson(lessonId: String): Flow<List<NoteEntity>> = noteDao.getNotesByLesson(lessonId)

    fun getAllNotes(): Flow<List<NoteEntity>> = noteDao.getAllNotes()

    suspend fun addNote(lessonId: String, content: String) {
        noteDao.addNote(NoteEntity(lessonId = lessonId, content = content))
    }

    suspend fun updateNote(note: NoteEntity) {
        noteDao.updateNote(note.copy(updatedAt = System.currentTimeMillis()))
    }

    suspend fun deleteNote(note: NoteEntity) {
        noteDao.deleteNote(note)
    }

    // Quiz
    fun getQuizResults(lessonId: String): Flow<List<QuizResultEntity>> = quizDao.getQuizResults(lessonId)

    fun getAllQuizResults(): Flow<List<QuizResultEntity>> = quizDao.getAllQuizResults()

    fun getAverageScore(): Flow<Float?> = quizDao.getAverageScore()

    fun getTotalQuizzesTaken(): Flow<Int> = quizDao.getTotalQuizzesTaken()

    fun getBestScore(lessonId: String): Flow<Int?> = quizDao.getBestScore(lessonId)

    suspend fun saveQuizResult(lessonId: String, levelId: String, total: Int, correct: Int) {
        val score = if (total > 0) (correct * 100) / total else 0
        val now = System.currentTimeMillis()
        quizDao.addQuizResult(
            QuizResultEntity(
                lessonId = lessonId,
                levelId = levelId,
                totalQuestions = total,
                correctAnswers = correct,
                score = score,
                completedAt = now
            )
        )
        val existing = progressDao.getProgressOnce(lessonId)
        progressDao.upsertProgress(
            UserProgressEntity(
                lessonId = lessonId,
                levelId = levelId,
                completed = (existing?.completed == true) || (score >= 70),
                quizScore = maxOf(existing?.quizScore ?: 0, score),
                quizAttempts = (existing?.quizAttempts ?: 0) + 1,
                lastAccessed = now
            )
        )
        recordStudyDay()
    }

    // Study Streak
    fun getTotalStudyDays(): Flow<Int> = streakDao.getTotalStudyDays()

    fun getCurrentStreak(): Flow<Int> = streakDao.getAllStreaks().map { streaks ->
        if (streaks.isEmpty()) return@map 0
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        val today = sdf.format(Date())
        val sortedDates = streaks.map { it.date }.sorted().reversed()
        if (sortedDates.first() != today && sortedDates.first() != getYesterdayDate()) return@map 0
        var streak = 1
        for (i in 0 until sortedDates.size - 1) {
            val current = sdf.parse(sortedDates[i])
            val next = sdf.parse(sortedDates[i + 1])
            if (current != null && next != null) {
                val diffDays = Math.round((current.time - next.time).toDouble() / (1000 * 60 * 60 * 24))
                if (diffDays == 1L) streak++ else break
            }
        }
        streak
    }

    private suspend fun recordStudyDay() {
        val today = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
        val existing = streakDao.getStreakByDate(today)
        streakDao.upsertStreak(
            StudyStreakEntity(date = today, minutesStudied = (existing?.minutesStudied ?: 0) + 5)
        )
    }

    private fun getYesterdayDate(): String {
        val cal = Calendar.getInstance()
        cal.add(Calendar.DAY_OF_YEAR, -1)
        return SimpleDateFormat("yyyy-MM-dd", Locale.US).format(cal.time)
    }
}
