package com.example.data.repository

import com.example.data.local.PasswordHasher
import com.example.data.local.QuizAttemptEntity
import com.example.data.local.SettingsDataStore
import com.example.data.local.StudentDao
import com.example.data.local.StudentEntity
import com.example.data.local.SupportTicketEntity
import com.example.data.local.UserPreferences
import com.example.model.AppDestination
import com.example.model.EducationLevel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf

sealed interface AuthResult {
    data class Success(val student: StudentEntity) : AuthResult
    data class Error(val message: String) : AuthResult
}

class AllStudyRepository(
    private val studentDao: StudentDao,
    private val settingsDataStore: SettingsDataStore
) {
    val preferencesFlow: Flow<UserPreferences> = settingsDataStore.preferencesFlow
    val allStudentsFlow: Flow<List<StudentEntity>> = studentDao.observeAllStudents()
    val ticketsFlow: Flow<List<SupportTicketEntity>> = studentDao.observeTickets()

    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    val activeStudentFlow: Flow<StudentEntity?> = preferencesFlow.flatMapLatest { prefs ->
        if (prefs.activeUsername.isBlank()) flowOf(null)
        else studentDao.observeStudent(prefs.activeUsername)
    }

    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    val quizHistoryFlow: Flow<List<QuizAttemptEntity>> = preferencesFlow.flatMapLatest { prefs ->
        if (prefs.activeUsername.isBlank()) flowOf(emptyList())
        else studentDao.observeAttempts(prefs.activeUsername)
    }

    suspend fun ensureDemoStudentExists() {
        val existing = studentDao.findByUsername("siswa_demo")
        if (existing == null) {
            val salt = PasswordHasher.generateSalt()
            val hash = PasswordHasher.hashPassword("belajar123", salt)
            studentDao.insertStudent(
                StudentEntity(
                    username = "siswa_demo",
                    displayName = "Siswa Demo",
                    levelName = EducationLevel.SMP_8.name,
                    passwordSalt = salt,
                    passwordHash = hash,
                    isPremium = false,
                    premiumPlan = "Gratis"
                )
            )
        }
    }

    suspend fun login(rawUsername: String, password: String): AuthResult {
        val username = rawUsername.trim().lowercase().replace(" ", "_")
        if (username.isBlank() || password.isBlank()) {
            return AuthResult.Error("Nama siswa dan password wajib diisi.")
        }
        val student = studentDao.findByUsername(username)
            ?: return AuthResult.Error("Akun '$rawUsername' belum terdaftar. Silakan pilih mode Daftar Akun Baru.")
        if (!PasswordHasher.verify(password, student.passwordSalt, student.passwordHash)) {
            return AuthResult.Error("Password tidak sesuai. Periksa kembali atau ubah di Setting.")
        }
        settingsDataStore.setActiveUsername(student.username)
        return AuthResult.Success(student)
    }

    suspend fun register(
        displayName: String,
        password: String,
        level: EducationLevel
    ): AuthResult {
        val cleanName = displayName.trim()
        val username = cleanName.lowercase().replace(Regex("\\s+"), "_")
        if (cleanName.length < 2) {
            return AuthResult.Error("Nama siswa minimal 2 karakter.")
        }
        if (password.length < 4) {
            return AuthResult.Error("Password minimal 4 karakter.")
        }
        if (studentDao.findByUsername(username) != null) {
            return AuthResult.Error("Nama siswa sudah terdaftar. Silakan gunakan mode Masuk.")
        }
        val salt = PasswordHasher.generateSalt()
        val hash = PasswordHasher.hashPassword(password, salt)
        val entity = StudentEntity(
            username = username,
            displayName = cleanName,
            levelName = level.name,
            passwordSalt = salt,
            passwordHash = hash
        )
        studentDao.insertStudent(entity)
        settingsDataStore.setActiveUsername(username)
        settingsDataStore.setPreferredLevel(level)
        return AuthResult.Success(entity)
    }

    suspend fun logout() {
        settingsDataStore.setActiveUsername("")
    }

    suspend fun updatePassword(
        username: String,
        currentPassword: String,
        newPassword: String
    ): Result<Unit> {
        val student = studentDao.findByUsername(username)
            ?: return Result.failure(IllegalStateException("Akun tidak ditemukan."))
        if (!PasswordHasher.verify(currentPassword, student.passwordSalt, student.passwordHash)) {
            return Result.failure(IllegalArgumentException("Password lama tidak cocok."))
        }
        if (newPassword.length < 4) {
            return Result.failure(IllegalArgumentException("Password baru minimal 4 karakter."))
        }
        val newSalt = PasswordHasher.generateSalt()
        val newHash = PasswordHasher.hashPassword(newPassword, newSalt)
        studentDao.updateStudent(student.copy(passwordSalt = newSalt, passwordHash = newHash))
        return Result.success(Unit)
    }

    suspend fun activatePremium(username: String, planName: String, voucherCode: String): Result<String> {
        val student = studentDao.findByUsername(username)
            ?: return Result.failure(IllegalStateException("Silakan masuk terlebih dahulu."))
        val normalized = voucherCode.trim().uppercase()
        val validCodes = setOf("ALLSTUDYPRO", "BELAJAR2026", "PRABAYAR789", "")
        if (normalized.isNotEmpty() && normalized !in validCodes) {
            return Result.failure(IllegalArgumentException("Kode prabayar tidak valid. Coba: ALLSTUDYPRO atau BELAJAR2026"))
        }
        studentDao.updateStudent(student.copy(isPremium = true, premiumPlan = planName))
        return Result.success("Paket $planName aktif! Seluruh 30 PG & 5 Essay terbuka.")
    }

    suspend fun deactivatePremiumForDemo(username: String) {
        val student = studentDao.findByUsername(username) ?: return
        studentDao.updateStudent(student.copy(isPremium = false, premiumPlan = "Gratis"))
    }

    suspend fun recordQuizAttempt(
        username: String,
        mcqCorrect: Int,
        mcqTotal: Int,
        essayScore: Int,
        essayMax: Int,
        finalScorePercent: Int,
        usedAutoSolve: Boolean
    ) {
        if (username.isBlank()) return
        studentDao.insertAttempt(
            QuizAttemptEntity(
                studentUsername = username,
                mcqCorrect = mcqCorrect,
                mcqTotal = mcqTotal,
                essayScore = essayScore,
                essayMax = essayMax,
                finalScorePercent = finalScorePercent,
                usedAutoSolve = usedAutoSolve
            )
        )
        studentDao.findByUsername(username)?.let { student ->
            studentDao.updateStudent(student.copy(lastScore = finalScorePercent))
        }
    }

    suspend fun updateQuickResponseBest(username: String, durationMs: Long) {
        val student = studentDao.findByUsername(username) ?: return
        if (student.quickResponseBestMs == 0L || durationMs < student.quickResponseBestMs) {
            studentDao.updateStudent(student.copy(quickResponseBestMs = durationMs))
        }
    }

    suspend fun submitSupportTicket(
        studentName: String,
        category: String,
        description: String
    ): SupportTicketEntity {
        val reply = when (category) {
            "Bug / Error Kuis" -> "Tim Teknis CS telah mencatat laporan Anda. Gunakan tombol 'Ulangi Kuis' atau periksa filter jenjang pada layar Kuis."
            "Akses Premium / Prabayar" -> "Layanan Prabayar: pastikan kode voucher ALLSTUDYPRO atau BELAJAR2026 diinput tanpa spasi pada menu Aktivasi Premium."
            "Koneksi Canva & Respon Cepat" -> "Pastikan perangkat memiliki browser/aplikasi Canva terbaru, atau gunakan tombol 'Salin Prompt Desain' untuk langsung menempel di Canva."
            "Akun & Lupa Password" -> "Anda dapat mengganti password di menu Setting → Password atau mendaftarkan profil siswa baru dengan cepat."
            else -> "Terima kasih! Laporan Anda telah diterima oleh Customer Service Media Damar dan tersimpan di riwayat bantuan."
        }
        val ticket = SupportTicketEntity(
            studentName = studentName.ifBlank { "Tamu" },
            category = category,
            description = description.trim(),
            autoResponse = reply
        )
        studentDao.insertTicket(ticket)
        return ticket
    }

    suspend fun setDarkTheme(enabled: Boolean) = settingsDataStore.setDarkTheme(enabled)
    suspend fun setFontScale(scale: Float) = settingsDataStore.setFontScale(scale)
    suspend fun setDefaultPage(destination: AppDestination) = settingsDataStore.setDefaultPage(destination)
    suspend fun setPreferredLevel(level: EducationLevel) = settingsDataStore.setPreferredLevel(level)
    suspend fun setInstantFeedback(enabled: Boolean) = settingsDataStore.setInstantFeedback(enabled)
    suspend fun setContentViewMode(mode: com.example.model.ContentViewMode) = settingsDataStore.setContentViewMode(mode)
    suspend fun awardVideoXp(videoId: String, xpAmount: Int) = settingsDataStore.awardVideoXp(videoId, xpAmount)
    suspend fun addBonusXp(xpAmount: Int) = settingsDataStore.addBonusXp(xpAmount)
}
