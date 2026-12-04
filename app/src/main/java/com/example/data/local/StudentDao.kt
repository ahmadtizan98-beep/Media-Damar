package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface StudentDao {
    @Query("SELECT * FROM students ORDER BY createdAt DESC")
    fun observeAllStudents(): Flow<List<StudentEntity>>

    @Query("SELECT * FROM students WHERE username = :username LIMIT 1")
    suspend fun findByUsername(username: String): StudentEntity?

    @Query("SELECT * FROM students WHERE username = :username LIMIT 1")
    fun observeStudent(username: String): Flow<StudentEntity?>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertStudent(student: StudentEntity): Long

    @Update
    suspend fun updateStudent(student: StudentEntity)

    @Query("SELECT * FROM support_tickets ORDER BY createdAt DESC")
    fun observeTickets(): Flow<List<SupportTicketEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTicket(ticket: SupportTicketEntity): Long

    @Query("SELECT * FROM quiz_attempts WHERE studentUsername = :username ORDER BY completedAt DESC LIMIT 10")
    fun observeAttempts(username: String): Flow<List<QuizAttemptEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAttempt(attempt: QuizAttemptEntity): Long
}
