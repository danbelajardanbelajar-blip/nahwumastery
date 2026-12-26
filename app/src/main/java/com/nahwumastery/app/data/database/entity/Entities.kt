package com.nahwumastery.app.data.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_progress")
data class UserProgressEntity(
    @PrimaryKey val lessonId: String,
    val levelId: String,
    val completed: Boolean = false,
    val quizScore: Int = 0,
    val quizAttempts: Int = 0,
    val lastAccessed: Long = System.currentTimeMillis()
)

@Entity(tableName = "bookmarks")
data class BookmarkEntity(
    @PrimaryKey val lessonId: String,
    val levelId: String,
    val title: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "notes")
data class NoteEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val lessonId: String,
    val content: String,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "quiz_results")
data class QuizResultEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val lessonId: String,
    val levelId: String,
    val totalQuestions: Int,
    val correctAnswers: Int,
    val score: Int,
    val completedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "study_streak")
data class StudyStreakEntity(
    @PrimaryKey val date: String, // yyyy-MM-dd
    val minutesStudied: Int = 0
)
