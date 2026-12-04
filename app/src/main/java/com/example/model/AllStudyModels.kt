package com.example.model

enum class AppDestination(val route: String, val label: String) {
    MATERIALS("materials", "Materi"),
    SIMULATIONS("simulations", "Simulasi"),
    QUIZ("quiz", "Kuis"),
    CANVA_RESPONSE("canva_response", "Canva"),
    SUPPORT_SETTINGS("support_settings", "Setting & CS")
}

enum class EducationLevel(val label: String, val shortLabel: String) {
    ALL("Semua Jenjang", "Semua"),
    SD("SD (Sekolah Dasar)", "SD"),
    SMP_7("SMP Kelas 7", "Kelas 7"),
    SMP_8("SMP Kelas 8", "Kelas 8"),
    SMP_9("SMP Kelas 9", "Kelas 9"),
    SMA("SMA / SMK", "SMA"),
    KULIAH("Kuliah / Mahasiswa", "Kuliah")
}

enum class SubjectArea(val label: String, val shortName: String, val accentHex: Long) {
    MATEMATIKA("Matematika", "MTK", 0xFF2563EB),
    FISIKA("IPA Fisika", "Fisika", 0xFF0284C7),
    BIOLOGI("IPA Biologi", "Biologi", 0xFF059669),
    KIMIA("IPA Kimia", "Kimia", 0xFF7C3AED),
    BAHASA_INDONESIA("Bahasa Indonesia", "B. Indo", 0xFFDC2626),
    BAHASA_INGGRIS("Bahasa Inggris", "English", 0xFFD97706),
    IPS("IPS & Ekonomi", "IPS", 0xFF0D9488),
    INFORMATIKA("Informatika & TIK", "TIK", 0xFF4F46E5)
}

data class LessonSummary(
    val id: String,
    val subject: SubjectArea,
    val level: EducationLevel,
    val title: String,
    val subtitle: String,
    val keyPoints: List<String>,
    val formulaOrRule: String,
    val realWorldTip: String,
    val isPremium: Boolean = false
)

data class McqQuestion(
    val number: Int,
    val subject: SubjectArea,
    val level: EducationLevel,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
    val isPremium: Boolean = false
)

data class EssayQuestion(
    val number: Int,
    val subject: SubjectArea,
    val level: EducationLevel,
    val question: String,
    val modelAnswer: String,
    val keywords: List<String>,
    val rubricNote: String,
    val isPremium: Boolean = false
)

data class CanvaTemplateCard(
    val id: String,
    val subject: SubjectArea,
    val title: String,
    val description: String,
    val canvaUrl: String,
    val quickPrompt: String
)

data class QuickResponseCard(
    val id: String,
    val subject: SubjectArea,
    val stimulus: String,
    val choices: List<String>,
    val correctIndex: Int,
    val feedbackNote: String
)

enum class SimulationType(val title: String, val subject: SubjectArea, val shortDesc: String) {
    MATH_LINEAR_GRAPH("Grafik Linear & Geometri", SubjectArea.MATEMATIKA, "Atur gradien m, konstanta c & ukuran bangun"),
    PHYSICS_SOLAR_WAVE("Tata Surya & Gelombang", SubjectArea.FISIKA, "Animasi orbit planet & gelombang sinusoidal"),
    BIOLOGY_CIRCULATION("Peredaran Darah & Napas", SubjectArea.BIOLOGI, "Aliran sel darah merah & ritme paru-paru"),
    CHEMISTRY_ATOM_PH("Model Atom Bohr & Skala pH", SubjectArea.KIMIA, "Orbit elektron dinamis & uji pH asam-basa"),
    INDO_SPOK_BUILDER("Susun Kalimat Efektif SPOK", SubjectArea.BAHASA_INDONESIA, "Aktivitas merangkai Subjek-Predikat-Objek"),
    ENGLISH_TENSE_MACHINE("Mesin Tenses Timeline", SubjectArea.BAHASA_INGGRIS, "Visualisasi Past, Present, dan Future"),
    IPS_SUPPLY_DEMAND("Keseimbangan Pasar Ekonomi", SubjectArea.IPS, "Kurva permintaan & penawaran interaktif"),
    TECH_BINARY_LOGIC("Konverter Biner 8-Bit & LED", SubjectArea.INFORMATIKA, "Sakelar bit 0/1 dengan konversi ASCII live")
}

enum class ContentViewMode(val label: String) {
    AUTO("Otomatis Sesuai Jenjang"),
    STREAMING("Platform Video Streaming"),
    SD_GAMIFIED("SD Gamified (XP & Lencana)"),
    SAAS_MINIMAL("Minimalis SaaS Fokus")
}

data class LearningVideoItem(
    val id: String,
    val title: String,
    val subject: SubjectArea,
    val level: EducationLevel,
    val duration: String,
    val instructor: String,
    val summary: String,
    val scenes: List<String>,
    val xpReward: Int = 30,
    val isFeaturedToday: Boolean = false
)

data class StudentBadge(
    val id: String,
    val title: String,
    val description: String,
    val unlocked: Boolean,
    val accentHex: Long
)

