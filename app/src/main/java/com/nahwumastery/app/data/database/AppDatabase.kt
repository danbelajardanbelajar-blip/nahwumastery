package com.nahwumastery.app.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.nahwumastery.app.data.database.dao.*
import com.nahwumastery.app.data.database.entity.*

@Database(
    entities = [
        UserProgressEntity::class,
        BookmarkEntity::class,
        NoteEntity::class,
        QuizResultEntity::class,
        StudyStreakEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun progressDao(): ProgressDao
    abstract fun bookmarkDao(): BookmarkDao
    abstract fun noteDao(): NoteDao
    abstract fun quizDao(): QuizDao
    abstract fun studyStreakDao(): StudyStreakDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "nahwu_mastery_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
