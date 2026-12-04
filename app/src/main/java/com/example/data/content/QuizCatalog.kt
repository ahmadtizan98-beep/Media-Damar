package com.example.data.content

import com.example.model.EducationLevel
import com.example.model.EssayQuestion
import com.example.model.McqQuestion
import com.example.model.SubjectArea

object QuizCatalog {

    // 30 Soal Pilihan Ganda Lengkap (1..20 Gratis, 21..30 Premium/Prabayar)
    val mcqQuestions: List<McqQuestion> = listOf(
        McqQuestion(
            number = 1,
            subject = SubjectArea.MATEMATIKA,
            level = EducationLevel.SD,
            question = "Hasil dari 24 + 16 × 3 - 12 adalah...",
            options = listOf("108", "60", "48", "72"),
            correctIndex = 1,
            explanation = "Operasi perkalian didahulukan: 16 × 3 = 48. Lalu 24 + 48 - 12 = 60."
        ),
        McqQuestion(
            number = 2,
            subject = SubjectArea.MATEMATIKA,
            level = EducationLevel.SMP_7,
            question = "Jika 3x + 7 = 22, maka nilai x yang memenuhi persamaan adalah...",
            options = listOf("3", "4", "5", "6"),
            correctIndex = 2,
            explanation = "3x = 22 - 7 = 15, sehingga x = 15 / 3 = 5."
        ),
        McqQuestion(
            number = 3,
            subject = SubjectArea.MATEMATIKA,
            level = EducationLevel.SMP_8,
            question = "Sebuah segitiga siku-siku memiliki panjang sisi siku-siku 9 cm dan 12 cm. Panjang sisi miringnya adalah...",
            options = listOf("13 cm", "15 cm", "18 cm", "21 cm"),
            correctIndex = 1,
            explanation = "c = √(9² + 12²) = √(81 + 144) = √225 = 15 cm."
        ),
        McqQuestion(
            number = 4,
            subject = SubjectArea.MATEMATIKA,
            level = EducationLevel.SMP_9,
            question = "Gradien (kemiringan) dari garis lurus dengan persamaan y = -4x + 9 adalah...",
            options = listOf("9", "4", "-4", "-9"),
            correctIndex = 2,
            explanation = "Pada bentuk umum y = mx + c, nilai gradien adalah koefisien x yaitu m = -4."
        ),
        McqQuestion(
            number = 5,
            subject = SubjectArea.FISIKA,
            level = EducationLevel.SMP_8,
            question = "Sebuah mobil bergerak sejauh 180 km dalam waktu 3 jam. Kecepatan rata-rata mobil tersebut adalah...",
            options = listOf("45 km/jam", "50 km/jam", "60 km/jam", "90 km/jam"),
            correctIndex = 2,
            explanation = "Kecepatan v = jarak / waktu = 180 km / 3 jam = 60 km/jam."
        ),
        McqQuestion(
            number = 6,
            subject = SubjectArea.FISIKA,
            level = EducationLevel.SMP_8,
            question = "Benda bermassa 5 kg dikenai gaya sebesar 30 N. Percepatan yang dialami benda adalah...",
            options = listOf("5 m/s²", "6 m/s²", "25 m/s²", "150 m/s²"),
            correctIndex = 1,
            explanation = "Berdasarkan Hukum II Newton: a = F / m = 30 N / 5 kg = 6 m/s²."
        ),
        McqQuestion(
            number = 7,
            subject = SubjectArea.FISIKA,
            level = EducationLevel.SMP_9,
            question = "Sebuah rangkaian listrik memiliki kuat arus 2 A dan hambatan 12 Ohm. Besar tegangannya adalah...",
            options = listOf("6 Volt", "10 Volt", "14 Volt", "24 Volt"),
            correctIndex = 3,
            explanation = "Hukum Ohm: V = I × R = 2 A × 12 Ω = 24 Volt."
        ),
        McqQuestion(
            number = 8,
            subject = SubjectArea.BIOLOGI,
            level = EducationLevel.SMP_8,
            question = "Ruang jantung yang bertugas memompa darah kaya oksigen ke seluruh tubuh adalah...",
            options = listOf("Serambi kanan", "Bilik kanan", "Serambi kiri", "Bilik kiri"),
            correctIndex = 3,
            explanation = "Bilik kiri berdinding otot paling tebal untuk memompa darah bersih melalui aorta ke seluruh tubuh."
        ),
        McqQuestion(
            number = 9,
            subject = SubjectArea.BIOLOGI,
            level = EducationLevel.SMP_8,
            question = "Pertukaran gas oksigen (O₂) dan karbon dioksida (CO₂) di dalam paru-paru terjadi pada...",
            options = listOf("Laring", "Bronkiolus", "Alveolus", "Faring"),
            correctIndex = 2,
            explanation = "Alveolus merupakan gelembung-gelembung udara berdinding tipis tempat difusi O₂ dan CO₂."
        ),
        McqQuestion(
            number = 10,
            subject = SubjectArea.BIOLOGI,
            level = EducationLevel.SMP_7,
            question = "Proses fotosintesis pada tumbuhan hijau menghasilkan zat utama berupa...",
            options = listOf("Karbon dioksida dan air", "Glukosa dan oksigen", "Protein dan nitrogen", "Asam laktat dan energi"),
            correctIndex = 1,
            explanation = "Reaksi fotosintesis mengubah CO₂ dan H₂O dengan bantuan cahaya menjadi glukosa (C₆H₁₂O₆) dan O₂."
        ),
        McqQuestion(
            number = 11,
            subject = SubjectArea.KIMIA,
            level = EducationLevel.SMP_7,
            question = "Suatu larutan diuji dengan kertas lakmus biru dan warnanya berubah menjadi merah. Larutan tersebut bersifat...",
            options = listOf("Basa kuat", "Netral", "Asam", "Garam netral"),
            correctIndex = 2,
            explanation = "Larutan asam memiliki pH < 7 dan mengubah kertas lakmus biru menjadi merah."
        ),
        McqQuestion(
            number = 12,
            subject = SubjectArea.KIMIA,
            level = EducationLevel.SMP_9,
            question = "Partikel subatom yang bermuatan positif dan berada di dalam inti atom adalah...",
            options = listOf("Elektron", "Proton", "Neutron", "Foton"),
            correctIndex = 1,
            explanation = "Inti atom terdiri dari proton (+) dan neutron (netral), sedangkan elektron (-) mengorbit di kulit atom."
        ),
        McqQuestion(
            number = 13,
            subject = SubjectArea.KIMIA,
            level = EducationLevel.SMP_9,
            question = "Jumlah maksimum elektron yang dapat mengisi kulit kedua (kulit L, n=2) menurut model Bohr adalah...",
            options = listOf("2 elektron", "8 elektron", "18 elektron", "32 elektron"),
            correctIndex = 1,
            explanation = "Rumus kapasitas kulit 2n² untuk n=2 adalah 2 × (2²) = 8 elektron."
        ),
        McqQuestion(
            number = 14,
            subject = SubjectArea.BAHASA_INDONESIA,
            level = EducationLevel.SMP_7,
            question = "Pada kalimat 'Rina membaca buku sains di perpustakaan', kata 'di perpustakaan' berfungsi sebagai...",
            options = listOf("Subjek", "Predikat", "Objek", "Keterangan tempat"),
            correctIndex = 3,
            explanation = "'Rina' (S), 'membaca' (P), 'buku sains' (O), dan 'di perpustakaan' (Keterangan tempat)."
        ),
        McqQuestion(
            number = 15,
            subject = SubjectArea.BAHASA_INDONESIA,
            level = EducationLevel.SMP_8,
            question = "Kalimat berikut yang tergolong kalimat efektif dan tidak boros kata adalah...",
            options = listOf(
                "Para hadirin sekalian dimohon berdiri",
                "Semua siswa kelas 8 mengikuti simulasi IPA",
                "Agar supaya lulus, kita harus rajin belajar",
                "Dia naik ke atas panggung perlombaan"
            ),
            correctIndex = 1,
            explanation = "'Semua siswa kelas 8 mengikuti simulasi IPA' ringkas dan bebas pleonasme (seperti 'para hadirin sekalian' atau 'naik ke atas')."
        ),
        McqQuestion(
            number = 16,
            subject = SubjectArea.BAHASA_INGGRIS,
            level = EducationLevel.SMP_7,
            question = "Choose the correct Simple Present sentence for a daily habit:",
            options = listOf(
                "He study English every morning.",
                "He studies English every morning.",
                "He studying English every morning.",
                "He studied English every morning."
            ),
            correctIndex = 1,
            explanation = "Untuk subjek tunggal orang ketiga (He/She/It) pada Simple Present Tense, kata kerja ditambah -s/-es (studies)."
        ),
        McqQuestion(
            number = 17,
            subject = SubjectArea.BAHASA_INGGRIS,
            level = EducationLevel.SMP_8,
            question = "Change into Passive Voice: 'The teacher explains the simulation.'",
            options = listOf(
                "The simulation is explained by the teacher.",
                "The simulation was explaining by the teacher.",
                "The simulation explained by the teacher.",
                "The simulation is explain by the teacher."
            ),
            correctIndex = 0,
            explanation = "Pola Passive Simple Present: Subject + is/am/are + V3 → 'The simulation is explained by the teacher.'"
        ),
        McqQuestion(
            number = 18,
            subject = SubjectArea.IPS,
            level = EducationLevel.SMP_7,
            question = "Jika harga mangga di pasar meningkat tajam, maka menurut Hukum Permintaan jumlah yang diminta konsumen akan...",
            options = listOf("Meningkat", "Menurun", "Tidak berubah", "Menjadi tak terhingga"),
            correctIndex = 1,
            explanation = "Hukum Permintaan menyatakan harga berbanding terbalik dengan jumlah permintaan (ceteris paribus)."
        ),
        McqQuestion(
            number = 19,
            subject = SubjectArea.IPS,
            level = EducationLevel.SMP_8,
            question = "Secara astronomis, letak wilayah Indonesia berada pada garis lintang dan bujur...",
            options = listOf(
                "6°LU - 11°LS dan 95°BT - 141°BT",
                "10°LU - 15°LS dan 90°BT - 135°BT",
                "0°LU - 20°LS dan 100°BT - 150°BT",
                "6°LS - 11°LU dan 95°BB - 141°BB"
            ),
            correctIndex = 0,
            explanation = "Letak astronomis Indonesia adalah 6°LU–11°LS dan 95°BT–141°BT sehingga beriklim tropis."
        ),
        McqQuestion(
            number = 20,
            subject = SubjectArea.INFORMATIKA,
            level = EducationLevel.SMP_7,
            question = "Konversi bilangan biner 00001101 ke dalam sistem desimal menghasilkan angka...",
            options = listOf("11", "12", "13", "15"),
            correctIndex = 2,
            explanation = "00001101₂ = (1×8) + (1×4) + (0×2) + (1×1) = 8 + 4 + 1 = 13."
        ),

        // SOAL 21 - 30: PAKET PREMIUM / PRABAYAR
        McqQuestion(
            number = 21,
            subject = SubjectArea.MATEMATIKA,
            level = EducationLevel.SMA,
            question = "Turunan pertama dari fungsi f(x) = 3x² + 5x - 8 adalah...",
            options = listOf("3x + 5", "6x + 5", "6x - 8", "x³ + 5"),
            correctIndex = 1,
            explanation = "Menggunakan aturan pangkat d/dx(axⁿ) = a·n·xⁿ⁻¹, maka f'(x) = 6x + 5.",
            isPremium = true
        ),
        McqQuestion(
            number = 22,
            subject = SubjectArea.FISIKA,
            level = EducationLevel.SMA,
            question = "Sebuah gelombang merambat dengan frekuensi 50 Hz dan panjang gelombang 2 meter. Cepat rambat gelombangnya adalah...",
            options = listOf("25 m/s", "52 m/s", "100 m/s", "200 m/s"),
            correctIndex = 2,
            explanation = "Cepat rambat gelombang v = λ × f = 2 m × 50 Hz = 100 m/s.",
            isPremium = true
        ),
        McqQuestion(
            number = 23,
            subject = SubjectArea.BIOLOGI,
            level = EducationLevel.SMA,
            question = "Organel sel yang berfungsi sebagai tempat respirasi seluler penghasil ATP (energi) adalah...",
            options = listOf("Ribosom", "Mitokondria", "Lisosom", "Badan Golgi"),
            correctIndex = 1,
            explanation = "Mitokondria dikenal sebagai 'powerhouse of the cell' karena menghasilkan ATP lewat respirasi seluler.",
            isPremium = true
        ),
        McqQuestion(
            number = 24,
            subject = SubjectArea.KIMIA,
            level = EducationLevel.SMA,
            question = "Reaksi antara larutan Asam Klorida (HCl) dan Natrium Hidroksida (NaOH) menghasilkan...",
            options = listOf("NaCl dan H₂O", "Na₂O dan Cl₂", "H₂ dan NaCl", "CO₂ dan H₂O"),
            correctIndex = 0,
            explanation = "Reaksi penetralan Asam + Basa menghasilkan Garam (NaCl) dan Air (H₂O).",
            isPremium = true
        ),
        McqQuestion(
            number = 25,
            subject = SubjectArea.BAHASA_INDONESIA,
            level = EducationLevel.SMP_9,
            question = "Bagian teks eksplanasi yang berisi uraian proses sebab-akibat terjadinya suatu fenomena disebut...",
            options = listOf("Orientasi", "Deretan penjelas", "Abstraksi", "Koda"),
            correctIndex = 1,
            explanation = "Struktur teks eksplanasi terdiri dari Pernyataan Umum, Deretan Penjelas (sebab-akibat), dan Interpretasi.",
            isPremium = true
        ),
        McqQuestion(
            number = 26,
            subject = SubjectArea.BAHASA_INGGRIS,
            level = EducationLevel.KULIAH,
            question = "Which sentence correctly uses Conditional Type 2 (unreal present situation)?",
            options = listOf(
                "If I have time, I will join the seminar.",
                "If I had a supercomputer, I would simulate the galaxy.",
                "If I had studied, I would have passed.",
                "If I am rich, I bought a lab."
            ),
            correctIndex = 1,
            explanation = "Conditional Type 2 memakai pola: If + S + V2/were, S + would + V1.",
            isPremium = true
        ),
        McqQuestion(
            number = 27,
            subject = SubjectArea.IPS,
            level = EducationLevel.SMA,
            question = "Kondisi pasar di mana jumlah permintaan tepat sama dengan jumlah penawaran (Qd = Qs) disebut...",
            options = listOf("Inflasi pasar", "Monopoli harga", "Titik keseimbangan (Equilibrium)", "Defisit perdagangan"),
            correctIndex = 2,
            explanation = "Titik potong kurva permintaan dan penawaran adalah Equilibrium (harga dan jumlah keseimbangan).",
            isPremium = true
        ),
        McqQuestion(
            number = 28,
            subject = SubjectArea.INFORMATIKA,
            level = EducationLevel.SMP_9,
            question = "Gerbang logika AND akan menghasilkan output bernilai 1 (TRUE) hanya apabila...",
            options = listOf(
                "Salah satu input bernilai 1",
                "Semua input bernilai 0",
                "Semua input bernilai 1",
                "Input pertama 1 dan kedua 0"
            ),
            correctIndex = 2,
            explanation = "Gerbang AND (A · B) hanya menghasilkan 1 jika seluruh masukannya bernilai 1.",
            isPremium = true
        ),
        McqQuestion(
            number = 29,
            subject = SubjectArea.INFORMATIKA,
            level = EducationLevel.KULIAH,
            question = "Dalam pengembangan aplikasi web satu halaman, komponen yang bertugas mengatur warna, tata letak responsif, dan animasi transisi adalah...",
            options = listOf("SQL", "CSS", "BIOS", "DNS"),
            correctIndex = 1,
            explanation = "CSS (Cascading Style Sheets) mengatur presentasi visual, warna, layout responsif, dan animasi elemen HTML.",
            isPremium = true
        ),
        McqQuestion(
            number = 30,
            subject = SubjectArea.MATEMATIKA,
            level = EducationLevel.KULIAH,
            question = "Menurut teori sistem Respon Cepat dalam evaluasi belajar aktif, umpan balik langsung setelah menjawab membantu siswa...",
            options = listOf(
                "Menunda koreksi kesalahan hingga ujian akhir",
                "Memperkuat retensi memori dan memperbaiki miskonsepsi seketika",
                "Menghafal tanpa memahami langkah penyelesaian",
                "Mengurangi interaksi visual saat belajar"
            ),
            correctIndex = 1,
            explanation = "Teori Respon Cepat (Immediate Feedback) terbukti mempercepat perbaikan kesalahan konsep dan memperkuat daya ingat aktif.",
            isPremium = true
        )
    )

    // 5 Soal Essay Lengkap dengan Kunci Jawaban, Kata Kunci Auto-Nilai, & Pembahasan
    val essayQuestions: List<EssayQuestion> = listOf(
        EssayQuestion(
            number = 1,
            subject = SubjectArea.MATEMATIKA,
            level = EducationLevel.SMP_8,
            question = "Sebuah tangga sepanjang 10 meter disandarkan pada tembok. Jarak ujung bawah tangga ke tembok adalah 6 meter. Hitung tinggi tembok yang dicapai tangga dan jelaskan langkahnya!",
            modelAnswer = "Menggunakan Teorema Pythagoras (a² + b² = c²), diketahui sisi miring c = 10 m dan alas a = 6 m. Tinggi b = √(10² - 6²) = √(100 - 36) = √64 = 8 meter.",
            keywords = listOf("8", "pythagoras", "64", "100"),
            rubricNote = "Menyebutkan Teorema Pythagoras, perhitungan √(100 - 36) = √64, dan hasil akhir 8 meter."
        ),
        EssayQuestion(
            number = 2,
            subject = SubjectArea.BIOLOGI,
            level = EducationLevel.SMP_8,
            question = "Jelaskan secara singkat alur peredaran darah besar pada manusia dan fungsi utama alveolus pada paru-paru!",
            modelAnswer = "Peredaran darah besar mengalir dari bilik kiri jantung ke aorta, lalu ke seluruh tubuh membawa oksigen, dan kembali ke serambi kanan. Alveolus berfungsi sebagai tempat pertukaran gas O₂ dan CO₂ secara difusi.",
            keywords = listOf("bilik kiri", "serambi kanan", "oksigen", "difusi", "aorta"),
            rubricNote = "Menjelaskan alur Bilik Kiri → Tubuh → Serambi Kanan serta fungsi difusi O₂/CO₂ di alveolus."
        ),
        EssayQuestion(
            number = 3,
            subject = SubjectArea.BAHASA_INDONESIA,
            level = EducationLevel.SMP_7,
            question = "Perbaiki kalimat tidak efektif berikut menjadi kalimat efektif berpola SPOK: 'Para siswa-siswa sekalian sedang mendiskusikan tentang materi sistem tata surya di dalam ruang kelas.'",
            modelAnswer = "Para siswa sedang mendiskusikan materi sistem tata surya di ruang kelas.",
            keywords = listOf("para siswa", "mendiskusikan", "materi", "ruang kelas"),
            rubricNote = "Menghilangkan pleonasme ('para siswa-siswa sekalian' → 'para siswa') dan preposisi berlebih setelah kata kerja transitif ('mendiskusikan tentang' → 'mendiskusikan')."
        ),
        EssayQuestion(
            number = 4,
            subject = SubjectArea.IPS,
            level = EducationLevel.SMP_9,
            question = "Bagaimana kondisi harga dan jumlah barang saat kurva permintaan dan kurva penawaran berpotongan? Jelaskan contohnya dalam kehidupan sehari-hari!",
            modelAnswer = "Saat kurva permintaan dan penawaran berpotongan terbentuk titik keseimbangan pasar (Equilibrium), di mana jumlah barang yang diminta sama dengan jumlah yang ditawarkan (Qd = Qs). Contoh: harga cabai stabil saat pasokan petani sesuai kebutuhan pembeli.",
            keywords = listOf("keseimbangan", "equilibrium", "sama", "harga"),
            rubricNote = "Menyebutkan titik keseimbangan (Equilibrium), Qd = Qs, dan contoh pasar nyata.",
            isPremium = true
        ),
        EssayQuestion(
            number = 5,
            subject = SubjectArea.INFORMATIKA,
            level = EducationLevel.KULIAH,
            question = "Jelaskan hubungan HTML, CSS, dan JavaScript dalam media pembelajaran interaktif serta peran Teori Sistem Respon Cepat bersama Canva!",
            modelAnswer = "HTML membangun kerangka konten, CSS menata desain responsif yang nyaman dibaca di HP maupun laptop, dan JavaScript menjalankan simulasi serta evaluasi kuis secara otomatis. Teori Sistem Respon Cepat memberi umpan balik seketika, sedangkan Canva membantu menyajikan visual infografis yang menarik.",
            keywords = listOf("html", "css", "javascript", "respon", "canva"),
            rubricNote = "Menjelaskan peran HTML (struktur), CSS (tampilan), JS (interaksi), respon cepat, dan visual Canva.",
            isPremium = true
        )
    )
}
