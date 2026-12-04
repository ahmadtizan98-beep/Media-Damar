package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.content.LearningCatalog
import com.example.data.content.QuizCatalog
import com.example.data.local.AllStudyDatabase
import com.example.data.local.QuizAttemptEntity
import com.example.data.local.SettingsDataStore
import com.example.data.local.StudentEntity
import com.example.data.local.SupportTicketEntity
import com.example.data.local.UserPreferences
import com.example.data.repository.AllStudyRepository
import com.example.data.repository.AuthResult
import com.example.model.AppDestination
import com.example.model.EducationLevel
import com.example.model.SubjectArea
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class QuizUiState(
    val selectedSubjectFilter: SubjectArea? = null,
    val mcqAnswers: Map<Int, Int> = emptyMap(),
    val essayAnswers: Map<Int, String> = emptyMap(),
    val essayAutoScores: Map<Int, Int> = emptyMap(),
    val isSubmitted: Boolean = false,
    val usedAutoSolve: Boolean = false,
    val showPremiumDialog: Boolean = false,
    val finalScorePercent: Int = 0,
    val mcqCorrectCount: Int = 0,
    val essayTotalScore: Int = 0
)

data class QuickResponseUiState(
    val isRunning: Boolean = false,
    val currentIndex: Int = 0,
    val correctCount: Int = 0,
    val startTimeMs: Long = 0L,
    val lastElapsedMs: Long = 0L,
    val lastFeedback: String? = null,
    val lastWasCorrect: Boolean? = null,
    val isCompleted: Boolean = false
)

data class MainAppUiState(
    val isLoading: Boolean = true,
    val preferences: UserPreferences = UserPreferences(),
    val activeStudent: StudentEntity? = null,
    val allStudents: List<StudentEntity> = emptyList(),
    val quizHistory: List<QuizAttemptEntity> = emptyList(),
    val supportTickets: List<SupportTicketEntity> = emptyList(),
    val currentDestination: AppDestination = AppDestination.MATERIALS,
    val authFeedback: String? = null,
    val authIsError: Boolean = false,
    val statusBanner: String? = null
)

class AllStudyViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: AllStudyRepository by lazy {
        val db = AllStudyDatabase.getInstance(application)
        val prefs = SettingsDataStore(application)
        AllStudyRepository(db.studentDao(), prefs)
    }

    private val _currentDestination = MutableStateFlow(AppDestination.MATERIALS)
    private val _authFeedback = MutableStateFlow<Pair<String?, Boolean>>(null to false)
    private val _statusBanner = MutableStateFlow<String?>(null)
    private val _initializedDefaultPage = MutableStateFlow(false)

    private val _quizState = MutableStateFlow(QuizUiState())
    val quizState: StateFlow<QuizUiState> = _quizState.asStateFlow()

    private val _quickResponseState = MutableStateFlow(QuickResponseUiState())
    val quickResponseState: StateFlow<QuickResponseUiState> = _quickResponseState.asStateFlow()

    val uiState: StateFlow<MainAppUiState> = combine(
        repository.preferencesFlow,
        repository.activeStudentFlow,
        repository.allStudentsFlow,
        repository.quizHistoryFlow,
        repository.ticketsFlow,
        _currentDestination,
        _authFeedback,
        _statusBanner
    ) { values ->
        val prefs = values[0] as UserPreferences
        @Suppress("UNCHECKED_CAST")
        val student = values[1] as StudentEntity?
        @Suppress("UNCHECKED_CAST")
        val allStudents = values[2] as List<StudentEntity>
        @Suppress("UNCHECKED_CAST")
        val history = values[3] as List<QuizAttemptEntity>
        @Suppress("UNCHECKED_CAST")
        val tickets = values[4] as List<SupportTicketEntity>
        val dest = values[5] as AppDestination
        @Suppress("UNCHECKED_CAST")
        val authMsg = values[6] as Pair<String?, Boolean>
        val banner = values[7] as String?

        if (!_initializedDefaultPage.value) {
            _initializedDefaultPage.value = true
            _currentDestination.value = prefs.defaultPage
        }

        MainAppUiState(
            isLoading = false,
            preferences = prefs,
            activeStudent = student,
            allStudents = allStudents,
            quizHistory = history,
            supportTickets = tickets,
            currentDestination = dest,
            authFeedback = authMsg.first,
            authIsError = authMsg.second,
            statusBanner = banner
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = MainAppUiState()
    )

    init {
        viewModelScope.launch {
            repository.ensureDemoStudentExists()
        }
    }

    fun navigateTo(destination: AppDestination) {
        _currentDestination.value = destination
    }

    fun clearStatusBanner() {
        _statusBanner.value = null
    }

    fun showMessage(message: String) {
        _statusBanner.value = message
    }

    fun clearAuthFeedback() {
        _authFeedback.value = null to false
    }

    fun loginStudent(name: String, password: String) {
        viewModelScope.launch {
            when (val result = repository.login(name, password)) {
                is AuthResult.Success -> {
                    _authFeedback.value = null to false
                    _currentDestination.value = uiState.value.preferences.defaultPage
                    _statusBanner.value = "Selamat datang kembali, ${result.student.displayName}!"
                }
                is AuthResult.Error -> {
                    _authFeedback.value = result.message to true
                }
            }
        }
    }

    fun registerStudent(name: String, password: String, level: EducationLevel) {
        viewModelScope.launch {
            when (val result = repository.register(name, password, level)) {
                is AuthResult.Success -> {
                    _authFeedback.value = null to false
                    _currentDestination.value = uiState.value.preferences.defaultPage
                    _statusBanner.value = "Akun ${result.student.displayName} berhasil dibuat!"
                }
                is AuthResult.Error -> {
                    _authFeedback.value = result.message to true
                }
            }
        }
    }

    fun logoutStudent() {
        viewModelScope.launch {
            repository.logout()
            resetQuiz()
            _statusBanner.value = "Anda telah keluar dari akun siswa."
        }
    }

    fun updatePassword(currentPassword: String, newPassword: String) {
        val username = uiState.value.activeStudent?.username ?: return
        viewModelScope.launch {
            val result = repository.updatePassword(username, currentPassword, newPassword)
            _statusBanner.value = result.fold(
                onSuccess = { "Password berhasil diperbarui dan terenkripsi." },
                onFailure = { it.message ?: "Gagal memperbarui password." }
            )
        }
    }

    fun selectSubjectFilter(subject: SubjectArea?) {
        _quizState.update { it.copy(selectedSubjectFilter = subject) }
    }

    fun selectMcqAnswer(questionNumber: Int, optionIndex: Int) {
        val question = QuizCatalog.mcqQuestions.firstOrNull { it.number == questionNumber } ?: return
        val isPremiumUser = uiState.value.activeStudent?.isPremium == true
        if (question.isPremium && !isPremiumUser) {
            _quizState.update { it.copy(showPremiumDialog = true) }
            return
        }
        _quizState.update { state ->
            state.copy(mcqAnswers = state.mcqAnswers + (questionNumber to optionIndex))
        }
    }

    fun updateEssayAnswer(questionNumber: Int, text: String) {
        val essay = QuizCatalog.essayQuestions.firstOrNull { it.number == questionNumber } ?: return
        val isPremiumUser = uiState.value.activeStudent?.isPremium == true
        if (essay.isPremium && !isPremiumUser) {
            _quizState.update { it.copy(showPremiumDialog = true) }
            return
        }
        _quizState.update { state ->
            state.copy(essayAnswers = state.essayAnswers + (questionNumber to text))
        }
    }

    fun autoSolveAllQuestions() {
        val isPremiumUser = uiState.value.activeStudent?.isPremium == true
        val autoMcq = QuizCatalog.mcqQuestions
            .filter { !it.isPremium || isPremiumUser }
            .associate { it.number to it.correctIndex }
        val autoEssay = QuizCatalog.essayQuestions
            .filter { !it.isPremium || isPremiumUser }
            .associate { it.number to it.modelAnswer }

        _quizState.update { state ->
            state.copy(
                mcqAnswers = state.mcqAnswers + autoMcq,
                essayAnswers = state.essayAnswers + autoEssay,
                usedAutoSolve = true
            )
        }
        submitQuiz(usedAutoSolve = true)
    }

    fun submitQuiz(usedAutoSolve: Boolean = _quizState.value.usedAutoSolve) {
        val isPremiumUser = uiState.value.activeStudent?.isPremium == true
        val state = _quizState.value

        val accessibleMcq = QuizCatalog.mcqQuestions.filter { !it.isPremium || isPremiumUser }
        val accessibleEssay = QuizCatalog.essayQuestions.filter { !it.isPremium || isPremiumUser }

        val mcqCorrect = accessibleMcq.count { q -> state.mcqAnswers[q.number] == q.correctIndex }

        val essayScores = accessibleEssay.associate { essay ->
            val answerLower = (state.essayAnswers[essay.number] ?: "").lowercase()
            val matched = essay.keywords.count { kw -> answerLower.contains(kw.lowercase()) }
            val score = when {
                answerLower.isBlank() -> 0
                matched >= 3 -> 20
                matched == 2 -> 15
                matched == 1 -> 10
                answerLower.length >= 15 -> 8
                else -> 4
            }
            essay.number to score
        }

        val essaySum = essayScores.values.sum()
        val essayMax = accessibleEssay.size * 20
        val totalMaxPoints = (accessibleMcq.size * 2) + essayMax
        val earnedPoints = (mcqCorrect * 2) + essaySum
        val finalPercent = if (totalMaxPoints > 0) (earnedPoints * 100) / totalMaxPoints else 0

        _quizState.update {
            it.copy(
                isSubmitted = true,
                usedAutoSolve = usedAutoSolve,
                essayAutoScores = essayScores,
                mcqCorrectCount = mcqCorrect,
                essayTotalScore = essaySum,
                finalScorePercent = finalPercent
            )
        }

        val username = uiState.value.activeStudent?.username ?: ""
        viewModelScope.launch {
            repository.recordQuizAttempt(
                username = username,
                mcqCorrect = mcqCorrect,
                mcqTotal = accessibleMcq.size,
                essayScore = essaySum,
                essayMax = essayMax,
                finalScorePercent = finalPercent,
                usedAutoSolve = usedAutoSolve
            )
            repository.addBonusXp(40)
        }
    }

    fun resetQuiz() {
        _quizState.value = QuizUiState(selectedSubjectFilter = _quizState.value.selectedSubjectFilter)
    }

    fun setShowPremiumDialog(show: Boolean) {
        _quizState.update { it.copy(showPremiumDialog = show) }
    }

    fun activatePremium(planName: String, voucherCode: String) {
        val username = uiState.value.activeStudent?.username ?: return
        viewModelScope.launch {
            val result = repository.activatePremium(username, planName, voucherCode)
            result.fold(
                onSuccess = { msg ->
                    _quizState.update { it.copy(showPremiumDialog = false) }
                    _statusBanner.value = msg
                },
                onFailure = { err ->
                    _statusBanner.value = err.message ?: "Aktivasi gagal."
                }
            )
        }
    }

    fun deactivatePremium() {
        val username = uiState.value.activeStudent?.username ?: return
        viewModelScope.launch {
            repository.deactivatePremiumForDemo(username)
            _statusBanner.value = "Status kembali ke paket Gratis."
        }
    }

    // Quick Response Drill (Teori Sistem Respon Cepat Canva)
    fun startQuickResponseDrill() {
        _quickResponseState.value = QuickResponseUiState(
            isRunning = true,
            currentIndex = 0,
            correctCount = 0,
            startTimeMs = System.currentTimeMillis()
        )
    }

    fun answerQuickResponse(choiceIndex: Int) {
        val qr = _quickResponseState.value
        val drills = LearningCatalog.quickResponseDrills
        if (!qr.isRunning || qr.currentIndex >= drills.size) return

        val currentCard = drills[qr.currentIndex]
        val isCorrect = choiceIndex == currentCard.correctIndex
        val nextCorrect = if (isCorrect) qr.correctCount + 1 else qr.correctCount
        val nextIndex = qr.currentIndex + 1

        if (nextIndex >= drills.size) {
            val elapsed = (System.currentTimeMillis() - qr.startTimeMs).coerceAtLeast(1000L)
            _quickResponseState.value = qr.copy(
                isRunning = false,
                correctCount = nextCorrect,
                lastElapsedMs = elapsed,
                lastFeedback = currentCard.feedbackNote,
                lastWasCorrect = isCorrect,
                isCompleted = true
            )
            val username = uiState.value.activeStudent?.username
            if (!username.isNullOrBlank()) {
                viewModelScope.launch {
                    repository.updateQuickResponseBest(username, elapsed)
                    repository.addBonusXp(35)
                }
            }
        } else {
            _quickResponseState.value = qr.copy(
                currentIndex = nextIndex,
                correctCount = nextCorrect,
                lastFeedback = currentCard.feedbackNote,
                lastWasCorrect = isCorrect
            )
        }
    }

    fun submitSupportTicket(category: String, description: String) {
        if (description.trim().length < 5) {
            _statusBanner.value = "Mohon jelaskan kendala minimal 5 karakter."
            return
        }
        val name = uiState.value.activeStudent?.displayName ?: "Siswa"
        viewModelScope.launch {
            repository.submitSupportTicket(name, category, description)
            _statusBanner.value = "Tiket CS terkirim & langsung dianalisis sistem bantuan!"
        }
    }

    fun setDarkTheme(enabled: Boolean) {
        viewModelScope.launch { repository.setDarkTheme(enabled) }
    }

    fun setFontScale(scale: Float) {
        viewModelScope.launch { repository.setFontScale(scale) }
    }

    fun setDefaultPage(destination: AppDestination) {
        viewModelScope.launch { repository.setDefaultPage(destination) }
    }

    fun setPreferredLevel(level: EducationLevel) {
        viewModelScope.launch { repository.setPreferredLevel(level) }
    }

    fun setInstantFeedback(enabled: Boolean) {
        viewModelScope.launch { repository.setInstantFeedback(enabled) }
    }

    fun setContentViewMode(mode: com.example.model.ContentViewMode) {
        viewModelScope.launch { repository.setContentViewMode(mode) }
    }

    fun markVideoWatched(videoId: String, xpReward: Int) {
        viewModelScope.launch {
            repository.awardVideoXp(videoId, xpReward)
            _statusBanner.value = "+$xpReward XP diperoleh dari video pembelajaran!"
        }
    }
}
