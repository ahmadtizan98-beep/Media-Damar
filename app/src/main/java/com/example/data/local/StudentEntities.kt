package com.example.data.local

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "students",
    indices = [Index(value = ["username"], unique = true)]
)
data class StudentEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val username: String,
    val displayName: String,
    val levelName: String,
    val passwordSalt: String,
    val passwordHash: String,
    val isPremium: Boolean = false,
    val premiumPlan: String = "Gratis",
    val lastScore: Int = 0,
    val quickResponseBestMs: Long = 0L,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "support_tickets")
data class SupportTicketEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val studentName: String,
    val category: String,
    val description: String,
    val autoResponse: String,
    val status: String = "Ditangani",
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "quiz_attempts")
data class QuizAttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val studentUsername: String,
    val mcqCorrect: Int,
    val mcqTotal: Int,
    val essayScore: Int,
    val essayMax: Int,
    val finalScorePercent: Int,
    val usedAutoSolve: Boolean,
    val completedAt: Long = System.currentTimeMillis()
)
