package com.example.data.content

import com.example.model.CanvaTemplateCard
import com.example.model.EducationLevel
import com.example.model.LearningVideoItem
import com.example.model.LessonSummary
import com.example.model.QuickResponseCard
import com.example.model.StudentBadge
import com.example.model.SubjectArea

object LearningCatalog {

    val lessons: List<LessonSummary> = listOf(
        // MATEMATIKA
        LessonSummary(
            id = "mtk_1",
            subject = SubjectArea.MATEMATIKA,
            level = EducationLevel.SMP_7,
            title = "Sistem Bilangan, Aljabar & Persamaan Linear",
            subtitle = "Fondasi berhitung cepat dari SD hingga Aljabar SMP Kelas 7",
            keyPoints = listOf(
                "Bilangan bulat mencakup negatif, nol, dan positif; operasi dahulukan kurung, kali/bagi, lalu tambah/kurang.",
                "Variabel (seperti x atau y) mewakili nilai yang belum diketahui pada persamaan linear.",
                "Persamaan linear satu variabel ax + b = c diselesaikan dengan memindahkan konstanta secara seimbang."
            ),
            formulaOrRule = "y = m·x + c  |  ax + b = c → x = (c - b) / a",
            realWorldTip = "Menghitung total belanja dengan diskon toko dan ongkos kirim tetap menggunakan rumus y = mx + c."
        ),
        LessonSummary(
            id = "mtk_2",
            subject = SubjectArea.MATEMATIKA,
            level = EducationLevel.SMP_8,
            title = "Teorema Pythagoras, Bangun Ruang & Kalkulus Dasar",
            subtitle = "Hubungan sisi segitiga siku-siku (Kelas 8) hingga turunan (SMA/Kuliah)",
            keyPoints = listOf(
                "Pada segitiga siku-siku, kuadrat sisi miring sama dengan jumlah kuadrat dua sisi tegaknya.",
                "Volume prisma dan tabung dihitung dari Luas Alas × Tinggi.",
                "Di SMA/Kuliah, turunan f'(x) mengukur laju perubahan sesaat dari suatu fungsi."
            ),
            formulaOrRule = "a² + b² = c²  |  V_tabung = π·r²·t  |  d/dx(xⁿ) = n·xⁿ⁻¹",
            realWorldTip = "Arsitek memakai Pythagoras (3-4-5) untuk memastikan sudut dinding bangunan benar-benar 90°."
        ),

        // FISIKA
        LessonSummary(
            id = "fis_1",
            subject = SubjectArea.FISIKA,
            level = EducationLevel.SMP_8,
            title = "Sistem Gerak, Gaya Newton & Usaha Energi",
            subtitle = "Memahami hukum gerak benda di bumi dan tata surya",
            keyPoints = listOf(
                "Hukum I Newton (Kelembaman): benda mempertahankan keadaan diam atau gerak lurus beraturan bila resultan gaya = 0.",
                "Hukum II Newton: percepatan sebanding dengan gaya dan berbanding terbalik dengan massa (F = m·a).",
                "Energi mekanik adalah jumlah energi potensial (m·g·h) dan energi kinetik (½·m·v²)."
            ),
            formulaOrRule = "ΣF = m · a  |  v = s / t  |  Ek = ½ · m · v²",
            realWorldTip = "Sabuk pengaman mobil menahan tubuh saat rem mendadak karena hukum kelembaman Newton I."
        ),
        LessonSummary(
            id = "fis_2",
            subject = SubjectArea.FISIKA,
            level = EducationLevel.SMA,
            title = "Gelombang, Optik, Listrik & Orbit Tata Surya",
            subtitle = "Getaran harmonik, rangkaian listrik Ohm, dan gerak planet Kepler",
            keyPoints = listOf(
                "Cepat rambat gelombang bergantung pada panjang gelombang (λ) dan frekuensi (f).",
                "Hukum Ohm menyatakan tegangan sebanding dengan kuat arus dan hambatan (V = I·R).",
                "Planet mengorbit Matahari dalam lintasan elips; planet yang lebih dekat bergerak lebih cepat."
            ),
            formulaOrRule = "v = λ · f  |  V = I · R  |  T² ∝ r³",
            realWorldTip = "Sinyal Wi-Fi dan radio bekerja menggunakan gelombang elektromagnetik dengan frekuensi tertentu."
        ),

        // BIOLOGI
        LessonSummary(
            id = "bio_1",
            subject = SubjectArea.BIOLOGI,
            level = EducationLevel.SMP_8,
            title = "Sistem Pernapasan & Peredaran Darah Manusia",
            subtitle = "Alur oksigen dari paru-paru hingga dipompa jantung ke seluruh tubuh",
            keyPoints = listOf(
                "Inspirasi terjadi saat otot diafragma berkontraksi (mendatar), rongga dada membesar, dan udara masuk.",
                "Pertukaran gas O₂ dan CO₂ berlangsung secara difusi di alveolus paru-paru.",
                "Bilik kiri jantung memompa darah kaya oksigen ke seluruh tubuh melalui aorta."
            ),
            formulaOrRule = "Peredaran Besar: Bilik Kiri → Aorta → Tubuh → Serambi Kanan",
            realWorldTip = "Olahraga rutin memperkuat otot jantung sehingga volume darah tiap detak lebih efisien."
        ),
        LessonSummary(
            id = "bio_2",
            subject = SubjectArea.BIOLOGI,
            level = EducationLevel.SMP_7,
            title = "Sistem Pencernaan, Sel & Fotosintesis Ekosistem",
            subtitle = "Transformasi energi cahaya menjadi glukosa dan nutrisi sel",
            keyPoints = listOf(
                "Enzim amilase di mulut mengubah amilum menjadi maltosa; pepsin di lambung mencerna protein.",
                "Fotosintesis di kloroplas mengubah CO₂ + H₂O menjadi glukosa (C₆H₁₂O₆) dan oksigen.",
                "Dalam rantai makanan, energi mengalir dari produsen (tumbuhan) ke konsumen dan pengurai."
            ),
            formulaOrRule = "6 CO₂ + 6 H₂O + Cahaya → C₆H₁₂O₆ + 6 O₂",
            realWorldTip = "Menanam pohon di lingkungan sekolah meningkatkan kadar O₂ dan menyerap emisi CO₂."
        ),

        // KIMIA
        LessonSummary(
            id = "kim_1",
            subject = SubjectArea.KIMIA,
            level = EducationLevel.SMP_9,
            title = "Struktur Atom Bohr & Sistem Periodik Unsur",
            subtitle = "Proton, neutron, elektron valensi dan konfigurasi kulit atom",
            keyPoints = listOf(
                "Inti atom berisi proton (+) dan neutron (netral), sedangkan elektron (-) mengelilingi kulit atom.",
                "Nomor atom sama dengan jumlah proton (pada atom netral juga sama dengan jumlah elektron).",
                "Kapasitas maksimum elektron tiap kulit: K=2, L=8, M=18, N=32 (aturan 2n²)."
            ),
            formulaOrRule = "Kapasitas Kulit = 2·n²  |  Nomor Massa (A) = Proton + Neutron",
            realWorldTip = "Natrium (Na) dan Klorin (Cl) berikatan ionik membentuk garam dapur (NaCl) yang aman dikonsumsi."
        ),
        LessonSummary(
            id = "kim_2",
            subject = SubjectArea.KIMIA,
            level = EducationLevel.SMP_7,
            title = "Larutan Asam, Basa, Garam & Skala pH",
            subtitle = "Mengukur derajat keasaman zat sehari-hari dari pH 0 hingga 14",
            keyPoints = listOf(
                "Asam memiliki pH < 7 (melepas ion H⁺), terasa masam, dan memerahkan lakmus biru.",
                "Netral memiliki pH = 7 (contoh: air murni H₂O).",
                "Basa memiliki pH > 7 (melepas ion OH⁻), terasa licin, dan membirukan lakmus merah."
            ),
            formulaOrRule = "pH = -log[H⁺]  |  Asam + Basa → Garam + Air",
            realWorldTip = "Obat maag bersifat basa lemah untuk menetralkan kelebihan asam lambung (HCl).",
            isPremium = true
        ),

        // BAHASA INDONESIA
        LessonSummary(
            id = "ind_1",
            subject = SubjectArea.BAHASA_INDONESIA,
            level = EducationLevel.SMP_7,
            title = "Struktur Kalimat Efektif (SPOK) & Paragraf",
            subtitle = "Menulis kalimat lugas, baku, dan padu sesuai EYD V",
            keyPoints = listOf(
                "Kalimat lengkap minimal memiliki Subjek (S) dan Predikat (P), dapat dilengkapi Objek (O) dan Keterangan (K).",
                "Kalimat efektif menghindari pemborosan kata (pleonasme), seperti 'agar supaya' atau 'para siswa-siswa'.",
                "Paragraf deduktif meletakkan ide pokok di awal, sedangkan induktif di akhir paragraf."
            ),
            formulaOrRule = "Pola Inti: S + P + (O) + (Pel) + (K)",
            realWorldTip = "Ringkasan berita dan laporan praktikum yang jelas selalu memakai kalimat efektif berstruktur SPOK."
        ),
        LessonSummary(
            id = "ind_2",
            subject = SubjectArea.BAHASA_INDONESIA,
            level = EducationLevel.SMP_9,
            title = "Teks Eksplanasi, Prosedur & Majas Retoris",
            subtitle = "Menjelaskan fenomena alam/sosial dan menyusun langkah sistematis",
            keyPoints = listOf(
                "Teks eksplanasi tersusun atas pernyataan umum, deretan penjelas sebab-akibat, dan interpretasi.",
                "Teks prosedur memakai kata kerja imperatif (perintah) dan konjungsi urutan waktu.",
                "Majas metafora membandingkan langsung tanpa kata pembanding, sedangkan personifikasi memberi sifat manusia."
            ),
            formulaOrRule = "Eksplanasi = Pernyataan Umum → Sebab-Akibat → Interpretasi",
            realWorldTip = "Infografis edukasi di Canva memanfaatkan struktur teks prosedur yang ringkas dan padat."
        ),

        // BAHASA INGGRIS
        LessonSummary(
            id = "eng_1",
            subject = SubjectArea.BAHASA_INGGRIS,
            level = EducationLevel.SMP_8,
            title = "Sistem Tenses Utama (Past, Present, Future)",
            subtitle = "Menguasai pola waktu kata kerja Inggris secara visual",
            keyPoints = listOf(
                "Simple Present (V1 / V1+s/es) digunakan untuk fakta umum dan kebiasaan rutin.",
                "Simple Past (V2 / did + V1) menyatakan peristiwa yang selesai di masa lampau.",
                "Simple Future (will + V1 / going to) menyatakan rencana atau prediksi masa depan."
            ),
            formulaOrRule = "Present: S+V1(s) | Past: S+V2 | Future: S+will+V1",
            realWorldTip = "Mengganti keterangan waktu (yesterday, every day, tomorrow) otomatis menentukan tense kalimat."
        ),
        LessonSummary(
            id = "eng_2",
            subject = SubjectArea.BAHASA_INGGRIS,
            level = EducationLevel.SMA,
            title = "Active vs Passive Voice & Academic Reading",
            subtitle = "Mengubah fokus pelaku menjadi objek dalam kalimat akademik",
            keyPoints = listOf(
                "Passive Voice menggunakan pola 'to be + V3 (past participle)'.",
                "Subjek kalimat aktif menjadi pelaku (by + agent) atau dihilangkan bila tidak penting.",
                "Skimming mencari ide pokok teks, sedangkan scanning mencari informasi spesifik seperti angka atau nama."
            ),
            formulaOrRule = "Passive: Subject + be (am/is/are/was/were) + V3 + (by...)",
            realWorldTip = "Laporan ilmiah dan abstrak jurnal kuliah sering memakai Passive Voice agar lebih objektif."
        ),

        // IPS & EKONOMI
        LessonSummary(
            id = "ips_1",
            subject = SubjectArea.IPS,
            level = EducationLevel.SMP_7,
            title = "Sistem Ekonomi: Permintaan, Penawaran & Pasar",
            subtitle = "Bagaimana harga keseimbangan terbentuk di pasar",
            keyPoints = listOf(
                "Hukum Permintaan: bila harga naik, jumlah barang yang diminta turun (ceteris paribus).",
                "Hukum Penawaran: bila harga naik, jumlah barang yang ditawarkan produsen naik.",
                "Titik keseimbangan (Equilibrium) terjadi saat jumlah permintaan sama dengan jumlah penawaran (Qd = Qs)."
            ),
            formulaOrRule = "Equilibrium: Qd = Qs  |  P↑ → Qd↓ (Permintaan) & Qs↑ (Penawaran)",
            realWorldTip = "Saat musim panen raya, penawaran buah melimpah sehingga harga di pasar cenderung turun."
        ),
        LessonSummary(
            id = "ips_2",
            subject = SubjectArea.IPS,
            level = EducationLevel.SMP_9,
            title = "Geografi Nusantara, Iklim & Sejarah Kemerdekaan",
            subtitle = "Letak strategis Indonesia hingga tonggak persatuan bangsa",
            keyPoints = listOf(
                "Indonesia terletak di antara 2 benua (Asia-Australia) dan 2 samudra (Hindia-Pasifik), berada pada 6°LU–11°LS.",
                "Sumpah Pemuda 28 Oktober 1928 meneguhkan satu tanah air, satu bangsa, dan satu bahasa Indonesia.",
                "Proklamasi Kemerdekaan 17 Agustus 1945 menjadi dasar berdirinya negara kesatuan RI."
            ),
            formulaOrRule = "Astronomis RI: 6°LU – 11°LS dan 95°BT – 141°BT",
            realWorldTip = "Posisi silang Indonesia menjadikannya jalur perdagangan maritim strategis sejak era Nusantara."
        ),

        // INFORMATIKA / TIK
        LessonSummary(
            id = "tik_1",
            subject = SubjectArea.INFORMATIKA,
            level = EducationLevel.SMP_7,
            title = "Sistem Bilangan Biner & Logika Komputer",
            subtitle = "Bagaimana teks, gambar, dan instruksi diproses sebagai bit 0 dan 1",
            keyPoints = listOf(
                "Komputer bekerja dengan sistem biner (basis 2) yang hanya mengenal angka 0 (OFF) dan 1 (ON).",
                "1 Byte terdiri dari 8 Bit yang dapat merepresentasikan angka 0 hingga 255 atau satu karakter ASCII.",
                "Gerbang logika dasar meliputi AND (keduanya 1), OR (salah satu 1), dan NOT (pembalik nilai)."
            ),
            formulaOrRule = "8-Bit: 128 + 64 + 32 + 16 + 8 + 4 + 2 + 1 = 255",
            realWorldTip = "Setiap warna RGB di Canva dan layar HP disimpan sebagai angka biner 0–255."
        ),
        LessonSummary(
            id = "tik_2",
            subject = SubjectArea.INFORMATIKA,
            level = EducationLevel.KULIAH,
            title = "Algoritma, Struktur Data & Pengembangan Web",
            subtitle = "Alur HTML, CSS, JavaScript dan logika pemrograman modern",
            keyPoints = listOf(
                "Algoritma adalah langkah terurut yang pasti dan terbatas untuk menyelesaikan masalah komputasi.",
                "HTML menyusun struktur halaman, CSS mengatur tata letak visual, dan JavaScript memberi interaktivitas.",
                "Struktur data seperti Array, Stack, Queue, dan Hash Map menentukan efisiensi kecepatan program."
            ),
            formulaOrRule = "Web Stack: HTML (Struktur) + CSS (Gaya) + JS (Logika)",
            realWorldTip = "Aplikasi pembelajaran interaktif modern memadukan antarmuka responsif dan umpan balik real-time.",
            isPremium = true
        )
    )

    val canvaTemplates: List<CanvaTemplateCard> = listOf(
        CanvaTemplateCard(
            id = "canva_mtk",
            subject = SubjectArea.MATEMATIKA,
            title = "Poster Rumus Cepat & Peta Pikiran Aljabar",
            description = "Template kartu saku warna kontras tinggi untuk ringkasan rumus SD-Kuliah.",
            canvaUrl = "https://www.canva.com/templates/?query=math+infographic+study",
            quickPrompt = "Infografis ringkas rumus Matematika y=mx+c dan Pythagoras warna biru kobalt dan kuning"
        ),
        CanvaTemplateCard(
            id = "canva_ipa",
            subject = SubjectArea.BIOLOGI,
            title = "Diagram Sistem Organ & Siklus Sains Visual",
            description = "Desain anatomi peredaran darah, pernapasan, dan tata surya untuk presentasi kelas.",
            canvaUrl = "https://www.canva.com/templates/?query=science+diagram+education",
            quickPrompt = "Poster diagram sistem peredaran darah dan pernapasan manusia gaya vektor bersih ramah siswa"
        ),
        CanvaTemplateCard(
            id = "canva_bahasa",
            subject = SubjectArea.BAHASA_INGGRIS,
            title = "Flashcard Tenses & SPOK Respon Cepat",
            description = "Kartu kilat bolak-balik untuk latihan 3 detik penguasaan kosakata & grammar.",
            canvaUrl = "https://www.canva.com/templates/?query=english+flashcards+students",
            quickPrompt = "Flashcard edukasi Past Present Future Tenses warna cerah dengan contoh kalimat pendek"
        ),
        CanvaTemplateCard(
            id = "canva_tik",
            subject = SubjectArea.INFORMATIKA,
            title = "Slide Presentasi Algoritma & Sistem Biner",
            description = "Dek presentasi modern untuk tugas TIK, coding, dan proyek STEM.",
            canvaUrl = "https://www.canva.com/templates/?query=technology+presentation+school",
            quickPrompt = "Slide presentasi modern cara kerja sistem bilangan biner 0 dan 1 serta HTML CSS JS"
        )
    )

    val quickResponseDrills: List<QuickResponseCard> = listOf(
        QuickResponseCard(
            id = "qr_1",
            subject = SubjectArea.MATEMATIKA,
            stimulus = "Segitiga siku-siku dengan sisi tegak 6 cm dan 8 cm. Berapa sisi miringnya?",
            choices = listOf("10 cm", "12 cm", "14 cm"),
            correctIndex = 0,
            feedbackNote = "Tripel Pythagoras 6-8-10: √(6² + 8²) = √100 = 10 cm!"
        ),
        QuickResponseCard(
            id = "qr_2",
            subject = SubjectArea.FISIKA,
            stimulus = "Benda bermassa 4 kg didorong dengan percepatan 3 m/s². Gaya totalnya?",
            choices = listOf("7 N", "12 N", "1,3 N"),
            correctIndex = 1,
            feedbackNote = "Hukum II Newton: F = m × a = 4 × 3 = 12 Newton!"
        ),
        QuickResponseCard(
            id = "qr_3",
            subject = SubjectArea.BIOLOGI,
            stimulus = "Bagian paru-paru tempat pertukaran O₂ dan CO₂ berlangsung disebut...",
            choices = listOf("Bronkus", "Alveolus", "Trakea"),
            correctIndex = 1,
            feedbackNote = "Alveolus berdinding sangat tipis dan dikelilingi kapiler darah untuk difusi gas."
        ),
        QuickResponseCard(
            id = "qr_4",
            subject = SubjectArea.KIMIA,
            stimulus = "Air perasan lemon memiliki pH sekitar 2–3. Sifat larutannya adalah...",
            choices = listOf("Asam", "Netral", "Basa"),
            correctIndex = 0,
            feedbackNote = "Nilai pH < 7 menunjukkan sifat Asam!"
        ),
        QuickResponseCard(
            id = "qr_5",
            subject = SubjectArea.BAHASA_INDONESIA,
            stimulus = "Manakah kalimat efektif tanpa pemborosan kata?",
            choices = listOf("Para siswa-siswa belajar", "Siswa belajar di kelas", "Agar supaya pintar"),
            correctIndex = 1,
            feedbackNote = "'Siswa belajar di kelas' efektif; 'para siswa-siswa' dan 'agar supaya' adalah pleonasme."
        ),
        QuickResponseCard(
            id = "qr_6",
            subject = SubjectArea.BAHASA_INGGRIS,
            stimulus = "She ____ to the science lab yesterday.",
            choices = listOf("go", "goes", "went"),
            correctIndex = 2,
            feedbackNote = "Keterangan 'yesterday' memakai Simple Past Tense (V2: went)."
        ),
        QuickResponseCard(
            id = "qr_7",
            subject = SubjectArea.IPS,
            stimulus = "Jika harga barang naik (ceteris paribus), maka jumlah permintaan cenderung...",
            choices = listOf("Turun", "Naik drastis", "Selalu tetap"),
            correctIndex = 0,
            feedbackNote = "Hukum Permintaan: Harga dan jumlah permintaan berbanding terbalik."
        ),
        QuickResponseCard(
            id = "qr_8",
            subject = SubjectArea.INFORMATIKA,
            stimulus = "Nilai desimal dari bilangan biner 00001010 adalah...",
            choices = listOf("8", "10", "12"),
            correctIndex = 1,
            feedbackNote = "Bit ke-3 (8) + Bit ke-1 (2) = 10!"
        )
    )

    val learningVideos: List<LearningVideoItem> = listOf(
        LearningVideoItem(
            id = "vid_featured",
            title = "Materi Utama Hari Ini: Tata Surya, DNA & Geometri 3D",
            subject = SubjectArea.FISIKA,
            level = EducationLevel.ALL,
            duration = "03:15",
            instructor = "Guru Damar • Studio Sains",
            summary = "Rangkuman visual lintas mata pelajaran: bagaimana orbit planet, struktur DNA, dan bangun ruang saling terhubung lewat matematika.",
            scenes = listOf(
                "00:00 — Orbit Elips Planet & Hukum Kepler",
                "01:05 — Struktur Heliks Ganda DNA & Sel Hidup",
                "02:15 — Geometri Prisma & Sudut Ruang 3D"
            ),
            xpReward = 50,
            isFeaturedToday = true
        ),
        LearningVideoItem(
            id = "vid_mtk_1",
            title = "Trik Kilat Aljabar & Pythagoras",
            subject = SubjectArea.MATEMATIKA,
            level = EducationLevel.SMP_8,
            duration = "02:10",
            instructor = "Kak Raka • Matematika",
            summary = "Pahami pola cepat 3-4-5, 6-8-10, dan persamaan garis lurus y = mx + c.",
            scenes = listOf(
                "00:00 — Mengenal Sisi Miring Segitiga Siku-siku",
                "00:50 — Menghafal Tripel Pythagoras Populer",
                "01:35 — Contoh Soal Ujian Kelas 7 & 8"
            )
        ),
        LearningVideoItem(
            id = "vid_bio_1",
            title = "Petualangan Darah & Paru-Paru",
            subject = SubjectArea.BIOLOGI,
            level = EducationLevel.SD,
            duration = "02:45",
            instructor = "Bu Sari • IPA Seru",
            summary = "Ikuti perjalanan sel darah merah membawa oksigen dari alveolus paru-paru ke seluruh tubuh!",
            scenes = listOf(
                "00:00 — Udara Masuk Lewat Hidung & Trakea",
                "00:55 — Tukar Gas O₂ di Alveolus",
                "01:45 — Jantung Memompa Darah Bersih"
            )
        ),
        LearningVideoItem(
            id = "vid_kim_1",
            title = "Rahasia Warna Asam-Basa & pH",
            subject = SubjectArea.KIMIA,
            level = EducationLevel.SMP_7,
            duration = "01:55",
            instructor = "Kak Nadia • Lab Kimia",
            summary = "Kenapa lemon terasa masam (pH < 7) dan sabun terasa licin (pH > 7)? Lihat simulasi warnanya!",
            scenes = listOf(
                "00:00 — Skala pH 1 sampai 14",
                "00:45 — Uji Kertas Lakmus Merah & Biru",
                "01:20 — Reaksi Penetralan Jadi Garam + Air"
            )
        ),
        LearningVideoItem(
            id = "vid_eng_1",
            title = "Master 3 Tenses dalam 90 Detik",
            subject = SubjectArea.BAHASA_INGGRIS,
            level = EducationLevel.SMP_8,
            duration = "01:30",
            instructor = "Miss Clara • English Hub",
            summary = "Bedakan Past (V2), Present (V1), dan Future (will + V1) dengan garis waktu cepat.",
            scenes = listOf(
                "00:00 — Simple Present untuk Kebiasaan",
                "00:35 — Simple Past untuk Kejadian Lampau",
                "01:05 — Simple Future untuk Rencana Besok"
            )
        ),
        LearningVideoItem(
            id = "vid_tik_1",
            title = "Cara Komputer Membaca Biner 0 & 1",
            subject = SubjectArea.INFORMATIKA,
            level = EducationLevel.SMA,
            duration = "02:30",
            instructor = "Kak Dimas • Koding & Web",
            summary = "Mengubah sakelar 8-Bit menjadi angka desimal, huruf ASCII, dan dasar logika pemrograman.",
            scenes = listOf(
                "00:00 — Mengenal Bit 0 (OFF) dan 1 (ON)",
                "00:55 — Bobot 128, 64, 32, 16, 8, 4, 2, 1",
                "01:50 — Dari Biner ke Karakter & Warna RGB"
            )
        )
    )

    fun buildBadges(
        totalXp: Int,
        watchedCount: Int,
        quizAttemptsCount: Int,
        bestQuickResponseMs: Long,
        isPremium: Boolean
    ): List<StudentBadge> = listOf(
        StudentBadge(
            id = "badge_starter",
            title = "Bintang Pemula",
            description = "Masuk & mulai belajar di Media Damar",
            unlocked = true,
            accentHex = 0xFFF59E0B
        ),
        StudentBadge(
            id = "badge_video",
            title = "Penonton Aktif",
            description = "Tonton minimal 1 video materi ($watchedCount/1)",
            unlocked = watchedCount >= 1,
            accentHex = 0xFF2563EB
        ),
        StudentBadge(
            id = "badge_quiz",
            title = "Juara Kuis",
            description = "Selesaikan minimal 1 sesi kuis ($quizAttemptsCount/1)",
            unlocked = quizAttemptsCount >= 1,
            accentHex = 0xFF059669
        ),
        StudentBadge(
            id = "badge_speed",
            title = "Kilat Respon",
            description = "Selesaikan sesi Respon Cepat Canva",
            unlocked = bestQuickResponseMs > 0L,
            accentHex = 0xFF7C3AED
        ),
        StudentBadge(
            id = "badge_xp",
            title = "Kolektor 250 XP",
            description = "Kumpulkan total 250 XP belajar ($totalXp/250)",
            unlocked = totalXp >= 250 || isPremium,
            accentHex = 0xFFDC2626
        )
    )
}

