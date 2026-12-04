package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [StudentEntity::class, SupportTicketEntity::class, QuizAttemptEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AllStudyDatabase : RoomDatabase() {
    abstract fun studentDao(): StudentDao

    companion object {
        @Volatile
        private var INSTANCE: AllStudyDatabase? = null

        fun getInstance(context: Context): AllStudyDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AllStudyDatabase::class.java,
                    "all_study_db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
