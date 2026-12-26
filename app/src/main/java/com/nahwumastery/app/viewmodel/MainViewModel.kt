package com.nahwumastery.app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.nahwumastery.app.NahwuApp
import com.nahwumastery.app.data.database.entity.*
import com.nahwumastery.app.data.model.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = (application as NahwuApp).repository
    private val settings = (application as NahwuApp).settings

    // Content
    val levels: List<Level> = repository.getAllLevels()
    val badges: List<Badge> = repository.getAllBadges()

    // Progress
    val allProgress: StateFlow<List<UserProgressEntity>> = repository.getAllProgress()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val completedCount: StateFlow<Int> = repository.getCompletedCount()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val totalStudyDays: StateFlow<Int> = repository.getTotalStudyDays()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val currentStreak: StateFlow<Int> = repository.getCurrentStreak()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val averageScore: StateFlow<Float> = repository.getAverageScore()
        .map { it ?: 0f }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0f)

    val totalQuizzesTaken: StateFlow<Int> = repository.getTotalQuizzesTaken()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val allQuizResults: StateFlow<List<QuizResultEntity>> = repository.getAllQuizResults()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val currentLevelType: StateFlow<LevelType> = allProgress
        .map { progress ->
            val completedLevelTypes = levels.filter { level ->
                level.lessons.isNotEmpty() && level.lessons.all { lesson ->
                    progress.any { it.lessonId == lesson.id && it.completed }
                }
            }.map { it.type }.toSet()
            when {
                LevelType.LANJUTAN in completedLevelTypes -> LevelType.MAHIR
                LevelType.MENENGAH in completedLevelTypes -> LevelType.LANJUTAN
                LevelType.PEMULA in completedLevelTypes -> LevelType.MENENGAH
                else -> LevelType.PEMULA
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), LevelType.PEMULA)

    // Bookmarks
    val allBookmarks: StateFlow<List<BookmarkEntity>> = repository.getAllBookmarks()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Notes
    val allNotes: StateFlow<List<NoteEntity>> = repository.getAllNotes()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Quiz state
    private val _activeQuizLessonId = MutableStateFlow<String?>(null)
    val activeQuizLessonId: StateFlow<String?> = _activeQuizLessonId

    private val _currentQuizIndex = MutableStateFlow(0)
    val currentQuizIndex: StateFlow<Int> = _currentQuizIndex

    private val _quizScore = MutableStateFlow(0)
    val quizScore: StateFlow<Int> = _quizScore

    private val _quizFinished = MutableStateFlow(false)
    val quizFinished: StateFlow<Boolean> = _quizFinished

    private val _selectedAnswer = MutableStateFlow(-1)
    val selectedAnswer: StateFlow<Int> = _selectedAnswer

    private val _showResult = MutableStateFlow(false)
    val showResult: StateFlow<Boolean> = _showResult

    /** Changes on every attempt, so answer options are shown in a new order each time. */
    private val _quizSeed = MutableStateFlow(0L)
    val quizSeed: StateFlow<Long> = _quizSeed

    // Dark mode
    val isDarkMode: StateFlow<Boolean> = settings.isDarkMode
        .stateIn(viewModelScope, SharingStarted.Eagerly, false)

    // Level locks
    val lockedLevelIds: StateFlow<Set<String>> = allProgress
        .map { lockedLevels(it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), lockedLevels(emptyList()))

    /** Lessons in a locked level, except the ones the user has already opened. */
    val lockedLessonIds: StateFlow<Set<String>> = allProgress
        .map { lockedLessons(it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), lockedLessons(emptyList()))

    private fun lockedLevels(progress: List<UserProgressEntity>): Set<String> {
        val completed = progress.filter { it.completed }.map { it.lessonId }.toSet()
        return levels.filter { level ->
            val required = level.requiredLevel?.let { id -> levels.find { it.id == id } }
            required != null && required.lessons.any { it.id !in completed }
        }.map { it.id }.toSet()
    }

    private fun lockedLessons(progress: List<UserProgressEntity>): Set<String> {
        val locked = lockedLevels(progress)
        val opened = progress.map { it.lessonId }.toSet()
        return levels.filter { it.id in locked }
            .flatMap { it.lessons }
            .map { it.id }
            .filter { it !in opened }
            .toSet()
    }

    // Functions
    fun getLevelById(id: String): Level? = repository.getLevelById(id)

    fun getLessonById(lessonId: String): Lesson? = repository.getLessonById(lessonId)

    fun getProgress(lessonId: String): Flow<UserProgressEntity?> = repository.getProgress(lessonId)

    fun getCompletedCountByLevel(levelId: String): Flow<Int> = repository.getCompletedCountByLevel(levelId)

    fun isBookmarked(lessonId: String): Flow<Boolean> = repository.isBookmarked(lessonId)

    fun getBestScore(lessonId: String): Flow<Int?> = repository.getBestScore(lessonId)

    fun updateProgress(lessonId: String, levelId: String) {
        viewModelScope.launch {
            repository.updateProgress(lessonId, levelId)
        }
    }

    fun markLessonCompleted(lessonId: String) {
        viewModelScope.launch {
            repository.markLessonCompleted(lessonId)
        }
    }

    fun toggleBookmark(lessonId: String, levelId: String, title: String) {
        viewModelScope.launch {
            repository.toggleBookmark(lessonId, levelId, title)
        }
    }

    fun addNote(lessonId: String, content: String) {
        viewModelScope.launch {
            repository.addNote(lessonId, content)
        }
    }

    fun deleteNote(note: NoteEntity) {
        viewModelScope.launch {
            repository.deleteNote(note)
        }
    }

    fun updateNote(note: NoteEntity, content: String) {
        viewModelScope.launch {
            repository.updateNote(note.copy(content = content))
        }
    }

    // Quiz control
    fun startQuiz(lessonId: String) {
        _quizSeed.value = System.nanoTime()
        _activeQuizLessonId.value = lessonId
        _currentQuizIndex.value = 0
        _quizScore.value = 0
        _quizFinished.value = false
        _selectedAnswer.value = -1
        _showResult.value = false
    }

    fun selectAnswer(index: Int) {
        if (_showResult.value) return
        _selectedAnswer.value = index
    }

    fun submitAnswer(correctAnswer: Int) {
        if (_showResult.value) return
        _showResult.value = true
        if (_selectedAnswer.value == correctAnswer) {
            _quizScore.value++
        }
    }

    fun submitArrangeAnswer(isCorrect: Boolean) {
        if (_showResult.value) return
        _showResult.value = true
        if (isCorrect) {
            _quizScore.value++
        }
    }

    fun nextQuestion(totalQuestions: Int) {
        // Ignore repeated taps that arrive before the UI has updated
        if (!_showResult.value || _quizFinished.value) return
        val next = _currentQuizIndex.value + 1
        if (next < totalQuestions) {
            _currentQuizIndex.value = next
            _selectedAnswer.value = -1
            _showResult.value = false
        } else {
            _quizFinished.value = true
            saveQuizResult(totalQuestions)
        }
    }

    // Saved here, once per attempt, so recreating the screen cannot store it again
    private fun saveQuizResult(totalQuestions: Int) {
        val lesson = _activeQuizLessonId.value?.let { getLessonById(it) } ?: return
        val correct = _quizScore.value
        viewModelScope.launch {
            repository.saveQuizResult(lesson.id, lesson.levelId, totalQuestions, correct)
        }
    }

    fun searchLessons(query: String): List<Lesson> = repository.searchLessons(query)

    fun setDarkMode(enabled: Boolean) {
        viewModelScope.launch {
            settings.setDarkMode(enabled)
        }
    }

    fun getTotalLessons(): Int = levels.sumOf { it.lessons.size }

    fun getCurrentLevelType(): LevelType = currentLevelType.value
}
