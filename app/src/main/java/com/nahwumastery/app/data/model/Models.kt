package com.nahwumastery.app.data.model

data class Level(
    val id: String,
    val type: LevelType,
    val title: String,
    val titleAr: String,
    val description: String,
    val icon: String,
    val lessons: List<Lesson>,
    val requiredLevel: String? = null
)

enum class LevelType(val label: String, val order: Int) {
    PEMULA("Pemula", 0),
    MENENGAH("Menengah", 1),
    LANJUTAN("Lanjutan", 2),
    MAHIR("Mahir", 3)
}

data class Lesson(
    val id: String,
    val levelId: String,
    val title: String,
    val titleAr: String,
    val order: Int,
    val summary: String,
    val sections: List<LessonSection>,
    val examples: List<LessonExample>,
    val quizQuestions: List<QuizQuestion>
)

data class LessonSection(
    val title: String,
    val content: String,
    val arabicText: String = "",
    val highlight: String = ""
)

data class LessonExample(
    val arabic: String,
    val transliteration: String,
    val translation: String,
    val analysis: String,
    val wordByWord: List<WordAnalysis> = emptyList()
)

data class WordAnalysis(
    val arabic: String,
    val meaning: String,
    val role: String,
    val irab: String = ""
)

data class QuizQuestion(
    val id: String,
    val lessonId: String,
    val question: String,
    val questionAr: String = "",
    val type: QuizType,
    val options: List<String>,
    val correctAnswer: Int,
    val explanation: String,
    /** ARRANGE_SENTENCE: other valid word orders, as indices into [options]. */
    val acceptedOrders: List<List<Int>> = emptyList()
)

enum class QuizType {
    MULTIPLE_CHOICE,
    ARRANGE_SENTENCE,
    GUESS_IRAB,
    TRUE_FALSE
}

data class Badge(
    val id: String,
    val title: String,
    val description: String,
    val icon: String,
    val requirement: String
)

data class UserProgress(
    val lessonId: String,
    val completed: Boolean,
    val quizScore: Int,
    val lastAccessed: Long
)

data class StudyStats(
    val totalLessonsCompleted: Int,
    val totalQuizzesTaken: Int,
    val averageScore: Float,
    val currentStreak: Int,
    val totalStudyDays: Int,
    val currentLevel: LevelType,
    val badges: List<Badge>
)
