package com.nahwumastery.app.data.database.dao

import androidx.room.*
import com.nahwumastery.app.data.database.entity.*
import kotlinx.coroutines.flow.Flow

@Dao
interface ProgressDao {
    @Query("SELECT * FROM user_progress WHERE lessonId = :lessonId")
    fun getProgress(lessonId: String): Flow<UserProgressEntity?>

    @Query("SELECT * FROM user_progress WHERE lessonId = :lessonId")
    suspend fun getProgressOnce(lessonId: String): UserProgressEntity?

    @Query("SELECT * FROM user_progress WHERE levelId = :levelId")
    fun getProgressByLevel(levelId: String): Flow<List<UserProgressEntity>>

    @Query("SELECT * FROM user_progress")
    fun getAllProgress(): Flow<List<UserProgressEntity>>

    @Query("SELECT COUNT(*) FROM user_progress WHERE completed = 1")
    fun getCompletedCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM user_progress WHERE completed = 1 AND levelId = :levelId")
    fun getCompletedCountByLevel(levelId: String): Flow<Int>

    @Upsert
    suspend fun upsertProgress(progress: UserProgressEntity)

    @Query("UPDATE user_progress SET completed = 1, lastAccessed = :time WHERE lessonId = :lessonId")
    suspend fun markCompleted(lessonId: String, time: Long = System.currentTimeMillis())
}

@Dao
interface BookmarkDao {
    @Query("SELECT * FROM bookmarks ORDER BY createdAt DESC")
    fun getAllBookmarks(): Flow<List<BookmarkEntity>>

    @Query("SELECT EXISTS(SELECT 1 FROM bookmarks WHERE lessonId = :lessonId)")
    fun isBookmarked(lessonId: String): Flow<Boolean>

    @Query("SELECT EXISTS(SELECT 1 FROM bookmarks WHERE lessonId = :lessonId)")
    suspend fun isBookmarkedOnce(lessonId: String): Boolean

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addBookmark(bookmark: BookmarkEntity)

    @Query("DELETE FROM bookmarks WHERE lessonId = :lessonId")
    suspend fun removeBookmark(lessonId: String)
}

@Dao
interface NoteDao {
    @Query("SELECT * FROM notes WHERE lessonId = :lessonId ORDER BY updatedAt DESC")
    fun getNotesByLesson(lessonId: String): Flow<List<NoteEntity>>

    @Query("SELECT * FROM notes ORDER BY updatedAt DESC")
    fun getAllNotes(): Flow<List<NoteEntity>>

    @Insert
    suspend fun addNote(note: NoteEntity)

    @Update
    suspend fun updateNote(note: NoteEntity)

    @Delete
    suspend fun deleteNote(note: NoteEntity)
}

@Dao
interface QuizDao {
    @Query("SELECT * FROM quiz_results WHERE lessonId = :lessonId ORDER BY completedAt DESC")
    fun getQuizResults(lessonId: String): Flow<List<QuizResultEntity>>

    @Query("SELECT * FROM quiz_results ORDER BY completedAt DESC")
    fun getAllQuizResults(): Flow<List<QuizResultEntity>>

    @Query("SELECT AVG(score) FROM quiz_results")
    fun getAverageScore(): Flow<Float?>

    @Query("SELECT COUNT(*) FROM quiz_results")
    fun getTotalQuizzesTaken(): Flow<Int>

    @Query("SELECT MAX(score) FROM quiz_results WHERE lessonId = :lessonId")
    fun getBestScore(lessonId: String): Flow<Int?>

    @Insert
    suspend fun addQuizResult(result: QuizResultEntity)
}

@Dao
interface StudyStreakDao {
    @Query("SELECT * FROM study_streak ORDER BY date DESC")
    fun getAllStreaks(): Flow<List<StudyStreakEntity>>

    @Query("SELECT * FROM study_streak WHERE date = :date")
    suspend fun getStreakByDate(date: String): StudyStreakEntity?

    @Upsert
    suspend fun upsertStreak(streak: StudyStreakEntity)

    @Query("SELECT COUNT(*) FROM study_streak")
    fun getTotalStudyDays(): Flow<Int>
}
