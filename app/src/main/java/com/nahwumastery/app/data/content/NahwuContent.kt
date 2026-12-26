package com.nahwumastery.app.data.content

import com.nahwumastery.app.data.model.*

object NahwuContent {

    fun getAllLevels(): List<Level> = listOf(
        levelPemula(),
        levelMenengah(),
        levelLanjutan(),
        levelMahir()
    )

    fun getAllBadges(): List<Badge> = listOf(
        Badge("b1", "Mubtadi'", "Selesaikan level Pemula", "🌱", "complete_pemula"),
        Badge("b2", "Mutawassith", "Selesaikan level Menengah", "📖", "complete_menengah"),
        Badge("b3", "Mutaqaddim", "Selesaikan level Lanjutan", "🏆", "complete_lanjutan"),
        Badge("b4", "Mahir", "Selesaikan level Mahir", "👑", "complete_mahir"),
        Badge("b5", "Quiz Master", "Raih skor 100% di 10 quiz", "⭐", "perfect_10"),
        Badge("b6", "Rajin Belajar", "Belajar 7 hari berturut-turut", "🔥", "streak_7"),
        Badge("b7", "Nahwu Scholar", "Selesaikan semua materi", "🎓", "complete_all"),
        Badge("b8", "Bookworm", "Bookmark 20 materi", "📚", "bookmark_20")
    )

    // ==================== LEVEL PEMULA ====================
    private fun levelPemula(): Level = Level(
        id = "pemula",
        type = LevelType.PEMULA,
        title = "Pemula",
        titleAr = "المبتدئ",
        description = "Dasar-dasar ilmu Nahwu untuk pemula. Pelajari fondasi tata bahasa Arab dari nol.",
        icon = "🌱",
        lessons = listOf(
            lessonPengertianNahwu(),
            lessonKalamKalimahJumlah(),
            lessonIsimFilHuruf(),
            lessonTandaIsim(),
            lessonTandaFiil(),
            lessonTandaHuruf(),
            lessonNakirahMarifah(),
            lessonMufradMutsannaJamak(),
            lessonIsimDhamir(),
            lessonMurabMabni()
        )
    )

    private fun lessonPengertianNahwu() = Lesson(
        id = "p1",
        levelId = "pemula",
        title = "Pengertian Ilmu Nahwu",
        titleAr = "تعريف علم النحو",
        order = 1,
        summary = "Mengenal apa itu ilmu Nahwu, tujuan, dan pentingnya dalam memahami bahasa Arab.",
        sections = listOf(
            LessonSection(
                title = "Apa itu Nahwu?",
                content = "Ilmu Nahwu (النحو) adalah ilmu yang mempelajari tentang keadaan akhir kata dalam bahasa Arab, baik dari segi i'rab (perubahan harakat akhir) maupun bina' (tetapnya harakat akhir). Nahwu sering disebut sebagai 'tulang punggung' bahasa Arab karena tanpa memahami nahwu, seseorang akan kesulitan memahami makna kalimat Arab dengan benar.",
                arabicText = "النَّحْوُ هُوَ عِلْمٌ بِأُصُولٍ تُعْرَفُ بِهَا أَحْوَالُ أَوَاخِرِ الكَلِمِ إِعْرَابًا وَبِنَاءً",
                highlight = "Nahwu = ilmu tentang keadaan akhir kata"
            ),
            LessonSection(
                title = "Mengapa Belajar Nahwu?",
                content = "1. Memahami Al-Quran dan Hadits dengan benar\n2. Menghindari kesalahan makna saat membaca teks Arab\n3. Mampu menganalisa (i'rab) setiap kata dalam kalimat\n4. Syarat utama mempelajari ilmu-ilmu Islam yang bersumber dari bahasa Arab\n5. Membedakan antara subjek, objek, dan kata keterangan dalam bahasa Arab"
            ),
            LessonSection(
                title = "Sejarah Singkat",
                content = "Ilmu Nahwu pertama kali disusun oleh Abu Al-Aswad Ad-Du'ali (أبو الأسود الدؤلي) atas perintah Khalifah Ali bin Abi Thalib radhiyallahu anhu. Beliau melihat banyak kesalahan berbahasa Arab yang mulai muncul seiring masuknya bangsa non-Arab ke Islam."
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "جَاءَ الطَّالِبُ",
                transliteration = "Jaa'a ath-thaalibu",
                translation = "Murid itu telah datang",
                analysis = "'الطَّالِبُ' dibaca dhammah (رفع) karena menjadi Fa'il (pelaku). Tanpa ilmu Nahwu, kita tidak tahu mengapa harus dibaca dhammah.",
                wordByWord = listOf(
                    WordAnalysis("جَاءَ", "datang", "Fi'il Madhi", "mabni fathah"),
                    WordAnalysis("الطَّالِبُ", "murid", "Fa'il", "marfu' bi dhammah")
                )
            ),
            LessonExample(
                arabic = "رَأَيْتُ الطَّالِبَ",
                transliteration = "Ra'aytu ath-thaaliba",
                translation = "Saya melihat murid itu",
                analysis = "'الطَّالِبَ' dibaca fathah (نصب) karena menjadi Maf'ul bih (objek). Perhatikan perubahannya dari contoh sebelumnya!",
                wordByWord = listOf(
                    WordAnalysis("رَأَيْتُ", "saya melihat", "Fi'il + Fa'il", "mabni dhammah"),
                    WordAnalysis("الطَّالِبَ", "murid", "Maf'ul bih", "manshub bi fathah")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("p1q1", "p1", "Apa definisi ilmu Nahwu?", "ما تعريف علم النحو؟", QuizType.MULTIPLE_CHOICE,
                listOf("Ilmu tentang asal-usul kata", "Ilmu tentang keadaan akhir kata Arab", "Ilmu tentang sastra Arab", "Ilmu tentang menulis Arab"),
                1, "Nahwu adalah ilmu tentang keadaan akhir kata (أحوال أواخر الكلم) dari segi i'rab dan bina'."),
            QuizQuestion("p1q2", "p1", "Siapa yang pertama kali menyusun ilmu Nahwu?", "", QuizType.MULTIPLE_CHOICE,
                listOf("Imam Syafi'i", "Abu Al-Aswad Ad-Du'ali", "Imam Sibawaih", "Ibnu Malik"),
                1, "Abu Al-Aswad Ad-Du'ali menyusun ilmu Nahwu atas perintah Khalifah Ali bin Abi Thalib."),
            QuizQuestion("p1q3", "p1", "Mengapa kata 'الطالب' berubah harakatnya dari dhammah ke fathah?", "", QuizType.MULTIPLE_CHOICE,
                listOf("Karena berbeda waktu", "Karena posisinya berubah dari fa'il ke maf'ul", "Karena huruf sebelumnya berbeda", "Tidak ada alasan khusus"),
                1, "Perubahan harakat akhir kata tergantung pada posisi (kedudukan) kata tersebut dalam kalimat."),
            QuizQuestion("p1q4", "p1", "Pernyataan: Ilmu Nahwu hanya membahas perubahan bentuk kata di tengah kata, bukan akhir kata.", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 1, "Salah. Perubahan akhir kata dibahas di Ilmu Nahwu, sedangkan perubahan bentuk/pola kata dibahas di Ilmu Sharaf.")
        )
    )

    private fun lessonKalamKalimahJumlah() = Lesson(
        id = "p2",
        levelId = "pemula",
        title = "Kalam, Kalimah, dan Jumlah",
        titleAr = "الكلام والكلمة والجملة",
        order = 2,
        summary = "Memahami perbedaan antara Kalam (ucapan bermakna), Kalimah (kata), dan Jumlah (kalimat).",
        sections = listOf(
            LessonSection(
                title = "Kalimah (الكلمة)",
                content = "Kalimah adalah satu kata tunggal dalam bahasa Arab yang memiliki makna. Contoh: كِتَابٌ (kitab/buku), ذَهَبَ (pergi), مِنْ (dari). Kalimah terbagi menjadi 3 jenis: Isim, Fi'il, dan Huruf.",
                arabicText = "الكَلِمَةُ: لَفْظٌ يَدُلُّ عَلَى مَعْنًى مُفْرَدٍ",
                highlight = "Kalimah = satu kata bermakna"
            ),
            LessonSection(
                title = "Kalam (الكلام)",
                content = "Kalam adalah susunan kata (minimal 2 kata) yang membentuk makna sempurna dan bermanfaat. Kalam harus memenuhi 3 syarat:\n1. Tersusun dari minimal 2 kata (مركب)\n2. Memberikan makna yang sempurna (مفيد)\n3. Menggunakan lafaz Arab (بالوضع)\n\nContoh Kalam: 'قَامَ زَيْدٌ' (Zaid berdiri) — ini kalam karena tersusun dari 2 kata dan maknanya sempurna.",
                arabicText = "الكَلَامُ: هُوَ اللَّفْظُ المُرَكَّبُ المُفِيدُ بِالوَضْعِ",
                highlight = "Kalam = susunan kata bermakna sempurna"
            ),
            LessonSection(
                title = "Jumlah (الجملة)",
                content = "Jumlah secara bahasa berarti 'kumpulan'. Dalam nahwu, jumlah adalah susunan kata dari 2 kata atau lebih. Jumlah terbagi dua:\n\n1. Jumlah Ismiyah (جملة اسمية): Kalimat yang diawali dengan Isim.\nContoh: الطَّالِبُ مُجْتَهِدٌ (Murid itu rajin)\n\n2. Jumlah Fi'liyah (جملة فعلية): Kalimat yang diawali dengan Fi'il.\nContoh: كَتَبَ الطَّالِبُ (Murid itu menulis)",
                arabicText = "الجُمْلَةُ: تَرْكِيبٌ مِنْ كَلِمَتَيْنِ أَوْ أَكْثَرَ"
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "قَامَ زَيْدٌ",
                transliteration = "Qaama Zaidun",
                translation = "Zaid telah berdiri",
                analysis = "Ini adalah KALAM karena: 1) Terdiri dari 2 kata, 2) Maknanya sempurna (kita tahu siapa yang berdiri). Juga merupakan Jumlah Fi'liyah.",
                wordByWord = listOf(
                    WordAnalysis("قَامَ", "berdiri", "Fi'il Madhi", ""),
                    WordAnalysis("زَيْدٌ", "Zaid", "Fa'il", "marfu'")
                )
            ),
            LessonExample(
                arabic = "العِلْمُ نُورٌ",
                transliteration = "Al-'ilmu nuurun",
                translation = "Ilmu itu cahaya",
                analysis = "Ini adalah Jumlah Ismiyah karena diawali Isim (العلم). العلم = Mubtada (subjek), نور = Khabar (predikat).",
                wordByWord = listOf(
                    WordAnalysis("العِلْمُ", "ilmu", "Mubtada", "marfu'"),
                    WordAnalysis("نُورٌ", "cahaya", "Khabar", "marfu'")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("p2q1", "p2", "Apa syarat Kalam?", "", QuizType.MULTIPLE_CHOICE,
                listOf("Satu kata bermakna", "Tersusun, bermakna sempurna, dan menggunakan lafaz Arab", "Dua kata apapun", "Kalimat panjang"),
                1, "Kalam harus murakkab (tersusun), mufid (bermakna sempurna), dan bil-wadh'i (menggunakan lafaz Arab)."),
            QuizQuestion("p2q2", "p2", "'العلمُ نورٌ' termasuk jenis jumlah apa?", "", QuizType.MULTIPLE_CHOICE,
                listOf("Jumlah Fi'liyah", "Jumlah Ismiyah", "Bukan jumlah", "Jumlah Syarthiyah"),
                1, "Jumlah Ismiyah karena diawali dengan Isim (العلم)."),
            QuizQuestion("p2q3", "p2", "Apa perbedaan Kalimah dan Kalam?", "", QuizType.MULTIPLE_CHOICE,
                listOf("Tidak ada perbedaan", "Kalimah = satu kata, Kalam = susunan kata bermakna sempurna", "Kalimah lebih panjang", "Kalam hanya 1 kata"),
                1, "Kalimah adalah satu kata tunggal, sedangkan Kalam adalah susunan kata yang membentuk makna sempurna."),
            QuizQuestion("p2q4", "p2", "Susun menjadi Kalam Mufid: 'Muhammad adalah seorang murid'", "", QuizType.ARRANGE_SENTENCE,
                listOf("مُحَمَّدٌ", "طَالِبٌ"), 0, "مُحَمَّدٌ طَالِبٌ adalah susunan lafaz berbahasa Arab yang sudah memberi makna sempurna (Kalam).")
        )
    )

    private fun lessonIsimFilHuruf() = Lesson(
        id = "p3",
        levelId = "pemula",
        title = "Isim, Fi'il, dan Huruf",
        titleAr = "الاسم والفعل والحرف",
        order = 3,
        summary = "Tiga pembagian utama kata dalam bahasa Arab: Isim (kata benda), Fi'il (kata kerja), Huruf (kata tugas).",
        sections = listOf(
            LessonSection(
                title = "Isim (الاسم)",
                content = "Isim adalah kata yang menunjukkan makna pada dirinya sendiri tanpa terikat waktu. Isim mencakup:\n• Nama orang: مُحَمَّدٌ (Muhammad)\n• Kata benda: كِتَابٌ (buku)\n• Kata sifat: كَبِيرٌ (besar)\n• Kata ganti: هُوَ (dia laki-laki)\n• Kata tunjuk: هَذَا (ini)",
                arabicText = "الاسمُ: كَلِمَةٌ دَلَّتْ عَلَى مَعْنًى فِي نَفْسِهَا وَلَمْ تَقْتَرِنْ بِزَمَنٍ",
                highlight = "Isim = kata bermakna tanpa waktu"
            ),
            LessonSection(
                title = "Fi'il (الفعل)",
                content = "Fi'il adalah kata yang menunjukkan makna pada dirinya sendiri dan terikat dengan waktu. Terbagi tiga:\n\n1. Fi'il Madhi (ماضٍ): Kata kerja lampau\n   Contoh: كَتَبَ (telah menulis)\n\n2. Fi'il Mudhari' (مضارع): Kata kerja kini/akan\n   Contoh: يَكْتُبُ (sedang/akan menulis)\n\n3. Fi'il Amr (أمر): Kata kerja perintah\n   Contoh: اُكْتُبْ (tulislah!)",
                arabicText = "الفِعْلُ: كَلِمَةٌ دَلَّتْ عَلَى مَعْنًى فِي نَفْسِهَا وَاقْتَرَنَتْ بِزَمَنٍ",
                highlight = "Fi'il = kata bermakna + terikat waktu"
            ),
            LessonSection(
                title = "Huruf (الحرف)",
                content = "Huruf adalah kata yang tidak memiliki makna sempurna kecuali jika digabungkan dengan kata lain. Contoh:\n• مِنْ (dari)\n• إِلَى (ke/kepada)\n• فِي (di/dalam)\n• عَلَى (di atas/atas)\n• إِنَّ (sesungguhnya)\n• هَلْ (apakah)",
                arabicText = "الحَرْفُ: كَلِمَةٌ لَا تَدُلُّ عَلَى مَعْنًى فِي نَفْسِهَا بَلْ فِي غَيْرِهَا",
                highlight = "Huruf = bermakna hanya jika digabung kata lain"
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "ذَهَبَ مُحَمَّدٌ إِلَى المَسْجِدِ",
                transliteration = "Dzahaba Muhammadun ilal masjidi",
                translation = "Muhammad pergi ke masjid",
                analysis = "ذهب = Fi'il (kata kerja lampau), محمد = Isim (nama orang), إلى = Huruf (kata depan), المسجد = Isim (kata benda)",
                wordByWord = listOf(
                    WordAnalysis("ذَهَبَ", "pergi", "Fi'il Madhi", ""),
                    WordAnalysis("مُحَمَّدٌ", "Muhammad", "Isim - Fa'il", "marfu'"),
                    WordAnalysis("إِلَى", "ke", "Huruf Jarr", ""),
                    WordAnalysis("المَسْجِدِ", "masjid", "Isim - Majrur", "majrur bi kasrah")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("p3q1", "p3", "Kata 'كِتَابٌ' (buku) termasuk jenis apa?", "", QuizType.MULTIPLE_CHOICE,
                listOf("Fi'il", "Huruf", "Isim", "Kalam"), 2, "كتاب adalah Isim karena menunjukkan makna (buku) tanpa terikat waktu."),
            QuizQuestion("p3q2", "p3", "Apa yang membedakan Fi'il dari Isim?", "", QuizType.MULTIPLE_CHOICE,
                listOf("Fi'il lebih panjang", "Fi'il terikat waktu, Isim tidak", "Tidak ada perbedaan", "Isim terikat waktu"),
                1, "Fi'il menunjukkan makna yang terikat waktu (lampau/kini/perintah), sedangkan Isim tidak."),
            QuizQuestion("p3q3", "p3", "Kata 'فِي' (di dalam) termasuk...", "", QuizType.MULTIPLE_CHOICE,
                listOf("Isim", "Fi'il", "Huruf", "Jumlah"), 2, "'في' adalah Huruf karena tidak bermakna sempurna kecuali digabung dengan kata lain."),
            QuizQuestion("p3q4", "p3", "'يَكْتُبُ' termasuk fi'il jenis apa?", "", QuizType.MULTIPLE_CHOICE,
                listOf("Fi'il Madhi", "Fi'il Mudhari'", "Fi'il Amr", "Bukan Fi'il"), 1, "يكتب adalah Fi'il Mudhari' (kata kerja kini/akan datang)."),
            QuizQuestion("p3q5", "p3", "Pernyataan: Semua kata yang bisa dimasuki 'ال' di depannya adalah Fi'il.", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 1, "Salah. ال (Alif Lam) adalah tanda khusus Isim, bukan Fi'il.")
        )
    )

    private fun lessonTandaIsim() = Lesson(
        id = "p4",
        levelId = "pemula",
        title = "Tanda-Tanda Isim",
        titleAr = "علامات الاسم",
        order = 4,
        summary = "Cara mengenali Isim dari tanda-tanda khasnya: Al, Tanwin, Jar, dan Nida'.",
        sections = listOf(
            LessonSection(
                title = "4 Tanda Isim",
                content = "Ada 4 tanda utama yang menunjukkan bahwa suatu kata adalah Isim:\n\n1. AL (ال) — Alif Lam di awal kata\n   Contoh: الكِتَابُ (buku itu)\n\n2. Tanwin (تنوين) — Bunyi 'n' di akhir\n   Contoh: كِتَابٌ (sebuah buku)\n\n3. Dimasuki Huruf Jar (حروف الجر)\n   Contoh: فِي البَيْتِ (di rumah)\n\n4. Huruf Nida' (حروف النداء)\n   Contoh: يَا مُحَمَّدُ (wahai Muhammad)",
                arabicText = "عَلَامَاتُ الاسْمِ: الْ، التَّنْوِينُ، الجَرُّ، النِّدَاءُ",
                highlight = "Al, Tanwin, Jar, Nida'"
            ),
            LessonSection(
                title = "Tips Mengenali Isim",
                content = "Jika Anda menemukan kata Arab dan ragu apakah itu Isim, cek:\n• Apakah ada 'ال' di awalnya? → Isim\n• Apakah ada tanwin (ٌ ً ٍ)? → Isim\n• Apakah bisa didahului huruf jar (في، من، إلى)? → Isim\n• Apakah bisa dipanggil dengan يا? → Isim\n\nJika salah satu tanda ada, dipastikan itu Isim!"
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "قَرَأْتُ الكِتَابَ فِي المَكْتَبَةِ",
                transliteration = "Qara'tu al-kitaaba fil maktabati",
                translation = "Saya membaca buku di perpustakaan",
                analysis = "الكتاب → Isim (tanda: ada ال). المكتبة → Isim (tanda: ada ال dan dimasuki huruf jar في).",
                wordByWord = listOf(
                    WordAnalysis("قَرَأْتُ", "saya membaca", "Fi'il + Fa'il", ""),
                    WordAnalysis("الكِتَابَ", "buku (itu)", "Isim - ada ال", "manshub"),
                    WordAnalysis("فِي", "di", "Huruf Jar", ""),
                    WordAnalysis("المَكْتَبَةِ", "perpustakaan", "Isim - ada ال + Jar", "majrur")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("p4q1", "p4", "Manakah yang BUKAN tanda Isim?", "", QuizType.MULTIPLE_CHOICE,
                listOf("Tanwin", "Alif Lam (ال)", "Huruf Jar", "قَدْ (qad)"), 3, "قَدْ adalah tanda Fi'il, bukan tanda Isim."),
            QuizQuestion("p4q2", "p4", "Kata 'طَالِبٌ' diketahui Isim karena tanda apa?", "", QuizType.MULTIPLE_CHOICE,
                listOf("Huruf Jar", "Alif Lam", "Tanwin (ٌ)", "Nida'"), 2, "Tanda tanwin (ٌ) pada akhir kata menunjukkan bahwa طالبٌ adalah Isim."),
            QuizQuestion("p4q3", "p4", "يَا أَحْمَدُ — kata أحمد diketahui Isim karena...", "", QuizType.MULTIPLE_CHOICE,
                listOf("Ada tanwin", "Ada ال", "Didahului huruf nida' يا", "Didahului huruf jar"), 2, "Huruf nida' يا sebelum أحمد menunjukkan bahwa kata tersebut adalah Isim."),
            QuizQuestion("p4q4", "p4", "Pernyataan: Satu kata Isim boleh memiliki tanda ال dan Tanwin sekaligus (misal: الكِتَابٌ).", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 1, "Salah. ال dan Tanwin tidak pernah berkumpul dalam satu kata Isim (harus pilih salah satu: الكِتَابُ atau كِتَابٌ).")
        )
    )

    private fun lessonTandaFiil() = Lesson(
        id = "p5",
        levelId = "pemula",
        title = "Tanda-Tanda Fi'il",
        titleAr = "علامات الفعل",
        order = 5,
        summary = "Mengenal tanda-tanda kata kerja (Fi'il) dalam bahasa Arab: Qad, Sin/Saufa, Ta' Ta'nits, dan Ya' Mukhatabah.",
        sections = listOf(
            LessonSection(
                title = "Tanda-Tanda Fi'il",
                content = "Tanda-tanda yang menunjukkan bahwa suatu kata adalah Fi'il:\n\n1. قَدْ (Qad) — bisa masuk sebelum fi'il\n   قَدْ كَتَبَ (sungguh telah menulis)\n   قَدْ يَكْتُبُ (mungkin menulis)\n\n2. سَ / سَوْفَ — tanda fi'il mudhari'\n   سَيَكْتُبُ (akan menulis)\n\n3. تَاء التَّأنِيثِ السَّاكِنَة — ta' ta'nits\n   كَتَبَتْ (dia perempuan menulis)\n\n4. يَاء المُخَاطَبَة — ya' mukhatabah\n   اُكْتُبِي (tulislah! — untuk perempuan)",
                arabicText = "عَلَامَاتُ الفِعْلِ: قَدْ، السِّينُ وَسَوْفَ، تَاءُ التَّأنِيثِ، يَاءُ المُخَاطَبَةِ"
            ),
            LessonSection(
                title = "Tanda Khusus per Jenis Fi'il",
                content = "• Fi'il Madhi: menerima Ta' Ta'nits Sakinah (تْ) dan Ta' Fa'il (تُ/تَ/تِ), contoh: قَرَأَتْ، قَرَأْتُ.\n• Fi'il Mudhari': menerima سَـ / سَوْفَ / لَمْ / لَنْ, contoh: سَأَذْهَبُ، لَمْ أَذْهَبْ.\n• Fi'il Amr: menunjukkan makna perintah dan menerima Ya' Mukhathabah (ي), contoh: اِجْتَهِدِي!",
                highlight = "Tidak semua tanda masuk ke semua fi'il — tiap jenis fi'il punya tanda khas"
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "قَدْ أَفْلَحَ المُؤْمِنُونَ",
                transliteration = "Qad aflaha al-mu'minuun",
                translation = "Sungguh telah beruntung orang-orang beriman",
                analysis = "قد + أفلح → 'قد' adalah tanda fi'il. 'أفلح' terbukti fi'il madhi karena bisa dimasuki قد.",
                wordByWord = listOf(
                    WordAnalysis("قَدْ", "sungguh", "Harf Tahqiq (tanda fi'il)", "mabni 'alas sukun"),
                    WordAnalysis("أَفْلَحَ", "telah beruntung", "Fi'il Madhi", "mabni 'alal fath"),
                    WordAnalysis("المُؤْمِنُونَ", "orang-orang beriman", "Fa'il", "marfu' bi wawu")
                )
            ),
            LessonExample(
                arabic = "سَيَعْلَمُونَ غَدًا",
                transliteration = "Sa ya'lamuuna ghadan",
                translation = "Mereka akan mengetahui besok",
                analysis = "سَـ + يعلمون → Huruf 'سَ' menunjukkan bahwa 'يعلمون' adalah fi'il mudhari'.",
                wordByWord = listOf(
                    WordAnalysis("سَـ", "akan", "Harf Istiqbal (tanda mudhari')", ""),
                    WordAnalysis("يَعْلَمُونَ", "mereka mengetahui", "Fi'il Mudhari' + Fa'il", "marfu' bi tsubutun nun"),
                    WordAnalysis("غَدًا", "besok", "Zharaf Zaman", "manshub bi fathah")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("p5q1", "p5", "Manakah yang merupakan tanda Fi'il?", "", QuizType.MULTIPLE_CHOICE,
                listOf("Tanwin", "Alif Lam (ال)", "قَدْ (Qad)", "Huruf Jar"), 2, "قد adalah tanda khusus fi'il."),
            QuizQuestion("p5q2", "p5", "Kata 'سَيَذْهَبُ' — huruf 'سَ' menunjukkan:", "", QuizType.MULTIPLE_CHOICE,
                listOf("Kata tersebut adalah Isim", "Kata tersebut adalah Fi'il Mudhari'", "Kata tersebut adalah Huruf", "Kata tersebut adalah Fi'il Madhi"),
                1, "Huruf سَـ/سوف hanya masuk pada fi'il mudhari' dan menunjukkan masa depan."),
            QuizQuestion("p5q3", "p5", "'كَتَبَتْ' — tanda fi'il yang ada adalah:", "", QuizType.MULTIPLE_CHOICE,
                listOf("قد", "السين", "تاء التأنيث الساكنة", "ياء المخاطبة"), 2, "Huruf تْ di akhir كتبتْ adalah ta' ta'nith sakinah, khusus masuk pada fi'il."),
            QuizQuestion("p5q4", "p5", "Pernyataan: Kata 'سَوْفَ' hanya bisa masuk pada Fi'il Mudhari'.", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 0, "Benar! سَـ dan سَوْفَ adalah tanda khusus Fi'il Mudhari' yang menunjukkan waktu akan datang.")
        )
    )

    private fun lessonTandaHuruf() = Lesson(
        id = "p6",
        levelId = "pemula",
        title = "Tanda-Tanda Huruf",
        titleAr = "علامات الحرف",
        order = 6,
        summary = "Huruf dikenali karena tidak menerima tanda-tanda Isim maupun tanda-tanda Fi'il.",
        sections = listOf(
            LessonSection(
                title = "Mengenali Huruf",
                content = "Huruf tidak memiliki tanda khusus seperti Isim atau Fi'il. Cara mengenalinya adalah dengan metode eliminasi:\n\nJika suatu kata:\n• TIDAK bisa diberi ال → bukan pasti Isim\n• TIDAK bisa diberi tanwin → bukan pasti Isim\n• TIDAK bisa dimasuki قد → bukan Fi'il\n• TIDAK bisa dimasuki السين → bukan Fi'il\n\nMaka kata itu adalah HURUF.",
                arabicText = "الحَرْفُ: مَا لَا يَقْبَلُ عَلَامَاتِ الاسْمِ وَلَا عَلَامَاتِ الفِعْلِ",
                highlight = "Huruf = tidak menerima tanda Isim maupun Fi'il"
            ),
            LessonSection(
                title = "Jenis-Jenis Huruf Penting",
                content = "Huruf Jar: مِنْ، إِلَى، عَنْ، عَلَى، فِي، بِ، لِ، كَ\nHuruf Athaf: وَ، فَ، ثُمَّ، أَوْ\nHuruf Nashab: أَنْ، لَنْ، كَيْ، إِذَنْ\nHuruf Jazm: لَمْ، لَمَّا، لَا (nahi), لَامُ الأمر\nHuruf Nida': يَا، أَيَا، هَيَا، أَيْ\nHuruf Nafi: لَا، مَا، لَمْ، لَنْ، لَيْسَ"
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "بِسْمِ اللهِ الرَّحْمَنِ الرَّحِيمِ",
                transliteration = "Bismillahir rahmanir rahiim",
                translation = "Dengan nama Allah Yang Maha Pengasih lagi Maha Penyayang",
                analysis = "بِ = Huruf Jar. Tidak bisa diberi ال, tanwin, قد, atau السين. Jadi terbukti Huruf.",
                wordByWord = listOf(
                    WordAnalysis("بِ", "dengan", "Huruf Jar", ""),
                    WordAnalysis("اسْمِ", "nama", "Isim Majrur", "majrur bi kasrah"),
                    WordAnalysis("اللهِ", "Allah", "Mudhaf ilaih", "majrur"),
                    WordAnalysis("الرَّحْمَنِ", "Yang Maha Pengasih", "Na'at/Sifat", "majrur"),
                    WordAnalysis("الرَّحِيمِ", "Yang Maha Penyayang", "Na'at/Sifat", "majrur")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("p6q1", "p6", "Bagaimana cara mengenali Huruf?", "", QuizType.MULTIPLE_CHOICE,
                listOf("Huruf selalu pendek", "Huruf punya tanda ال", "Huruf tidak menerima tanda Isim dan Fi'il", "Huruf selalu di awal kalimat"),
                2, "Huruf dikenali karena tidak menerima satupun tanda Isim (ال, tanwin, jar, nida') dan tanda Fi'il (قد, سَ/سوف, ta' ta'nits)."),
            QuizQuestion("p6q2", "p6", "Manakah yang termasuk Huruf Jar?", "", QuizType.MULTIPLE_CHOICE,
                listOf("كَتَبَ", "كِتَابٌ", "فِي", "يَكْتُبُ"), 2, "'فِي' (di/dalam) adalah salah satu Huruf Jar yang paling sering digunakan."),
            QuizQuestion("p6q3", "p6", "Pernyataan: Huruf bisa diberi tanwin di akhir katanya.", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 1, "Salah. Tanwin adalah tanda khusus Isim, tidak pernah masuk pada Huruf."),
            QuizQuestion("p6q4", "p6", "Susun frasa: 'Di dalam masjid'", "", QuizType.ARRANGE_SENTENCE,
                listOf("فِي", "المَسْجِدِ"), 0, "فِي (Huruf Jar) + المَسْجِدِ (Isim Majrur).")
        )
    )

    private fun lessonNakirahMarifah() = Lesson(
        id = "p7",
        levelId = "pemula",
        title = "Nakirah dan Ma'rifah",
        titleAr = "النكرة والمعرفة",
        order = 7,
        summary = "Membedakan isim umum (Nakirah) dan isim yang sudah tertentu/jelas (Ma'rifah) beserta 6 jenisnya.",
        sections = listOf(
            LessonSection(
                title = "Isim Nakirah (النكرة)",
                content = "Nakirah adalah isim yang menunjukkan sesuatu yang masih umum/belum tertentu.\n\nCiri paling mudah: biasanya bertanwin dan tidak memiliki ال.\n\nContoh:\n• رَجُلٌ (seorang laki-laki — siapa saja)\n• كِتَابٌ (sebuah buku — buku mana saja)\n• مَدِينَةٌ (sebuah kota)",
                arabicText = "النَّكِرَةُ: مَا دَلَّ عَلَى شَيْءٍ غَيْرِ مُعَيَّنٍ",
                highlight = "Nakirah = kata benda umum (belum spesifik)"
            ),
            LessonSection(
                title = "6 Macam Isim Ma'rifah (المعرفة)",
                content = "Ma'rifah adalah isim yang menunjuk pada sesuatu yang sudah tertentu/dikenal. Ada 6 jenis utama:\n\n1. Dhamir (Kata ganti): أَنَا، أَنْتَ، هُوَ\n2. 'Alam (Nama diri/tempat): مُحَمَّدٌ، مَكَّةُ\n3. Isim Isyarah (Kata tunjuk): هَذَا، ذَلِكَ\n4. Isim Maushul (Kata hubung): الَّذِي، الَّتِي\n5. Ber-Alif Lam (ال): الكِتَابُ، الرَّجُلُ\n6. Mudhaf kepada Ma'rifah: كِتَابُ مُحَمَّدٍ، بَيْتُهُ",
                arabicText = "المَعْرِفَةُ: مَا دَلَّ عَلَى شَيْءٍ مُعَيَّنٍ",
                highlight = "Jika isim nakirah diberi ال atau disandarkan ke ma'rifah, ia menjadi ma'rifah"
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "قَرَأَ الطَّالِبُ كِتَابًا جَدِيدًا",
                transliteration = "Qara'a ath-thaalibu kitaaban jadiidan",
                translation = "Murid itu membaca sebuah buku baru",
                analysis = "الطَّالِبُ adalah Ma'rifah karena ada ال, sedangkan كِتَابًا adalah Nakirah karena umum dan bertanwin.",
                wordByWord = listOf(
                    WordAnalysis("قَرَأَ", "membaca", "Fi'il Madhi", ""),
                    WordAnalysis("الطَّالِبُ", "murid itu", "Fa'il (Ma'rifah)", "marfu' bi dhammah"),
                    WordAnalysis("كِتَابًا", "sebuah buku", "Maf'ul Bih (Nakirah)", "manshub bi fathah"),
                    WordAnalysis("جَدِيدًا", "baru", "Na'at (Nakirah)", "manshub bi fathah")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("p7q1", "p7", "Manakah yang termasuk Isim Nakirah?", "", QuizType.MULTIPLE_CHOICE,
                listOf("الكِتَابُ", "مُحَمَّدٌ", "قَلَمٌ", "هَذَا"), 2, "قَلَمٌ (sebuah pena) masih umum dan bertanwin, jadi termasuk Nakirah."),
            QuizQuestion("p7q2", "p7", "Kata 'بَيْتُ اللَّهِ' (Rumah Allah) termasuk Ma'rifah jenis apa?", "", QuizType.MULTIPLE_CHOICE,
                listOf("Isim Dhamir", "Isim 'Alam", "Mudhaf kepada Ma'rifah", "Isim Isyarah"),
                2, "Kata بَيْتُ yang awalnya nakirah menjadi ma'rifah karena disandarkan (mudhaf) kepada lafaz اللَّهِ (Ma'rifah)."),
            QuizQuestion("p7q3", "p7", "Susun menjadi kalimat: 'Murid itu membaca sebuah buku'", "", QuizType.ARRANGE_SENTENCE,
                listOf("قَرَأَ", "الطَّالِبُ", "كِتَابًا"), 0, "Susunan jumlah fi'liyah yang benar: قَرَأَ (Fi'il) + الطَّالِبُ (Fa'il Ma'rifah) + كِتَابًا (Maf'ul Bih Nakirah).",
                acceptedOrders = listOf(listOf(1, 0, 2), listOf(0, 2, 1), listOf(2, 0, 1))),
            QuizQuestion("p7q4", "p7", "Pernyataan: Semua nama kota dan nama orang (seperti مَكَّةُ dan مُحَمَّدٌ) termasuk Isim Ma'rifah.", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 0, "Benar! Nama diri/tempat disebut Isim 'Alam dan termasuk salah satu dari 6 jenis Ma'rifah.")
        )
    )

    private fun lessonMufradMutsannaJamak() = Lesson(
        id = "p8",
        levelId = "pemula",
        title = "Mufrad, Mutsanna, dan Jamak",
        titleAr = "المفرد والمثنى والجمع",
        order = 8,
        summary = "Pembagian isim berdasarkan jumlahnya: tunggal (Mufrad), ganda (Mutsanna), dan banyak (Jamak).",
        sections = listOf(
            LessonSection(
                title = "Mufrad & Mutsanna",
                content = "1. Isim Mufrad (المفرد): menunjukkan 1 (tunggal).\n   Contoh: طَالِبٌ (1 murid), مُسْلِمَةٌ (1 muslimah).\n\n2. Isim Mutsanna (المثنى): menunjukkan 2 (ganda). Dibentuk dengan menambah انِ (saat rafa') atau يْنِ (saat nashab/jar).\n   Contoh: طَالِبَانِ / طَالِبَيْنِ (2 murid laki-laki).",
                arabicText = "طَالِبٌ ← طَالِبَانِ / طَالِبَيْنِ",
                highlight = "Mutsanna diakhiri انِ (rafa') atau يْنِ (nashab/jar)"
            ),
            LessonSection(
                title = "3 Jenis Jamak (الجمع)",
                content = "Jamak menunjukkan 3 atau lebih, terdiri dari:\n\n1. Jamak Mudzakkar Salim (laki-laki beraturan): tambah ونَ (rafa') atau ينَ (nashab/jar).\n   Contoh: مُسْلِمُونَ / مُسْلِمِينَ\n\n2. Jamak Mu'annats Salim (perempuan beraturan): ganti ة menjadi اتٌ (rafa') atau اتٍ (nashab/jar).\n   Contoh: مُسْلِمَاتٌ / مُسْلِمَاتٍ\n\n3. Jamak Taksir (jamak tak beraturan): berubah dari bentuk mufrad-nya.\n   Contoh: كِتَابٌ ← كُتُبٌ | طَالِبٌ ← طُلَّابٌ | بَيْتٌ ← بُيُوتٌ",
                highlight = "Jamak Taksir tidak punya rumus baku, dikenali lewat kamus & kebiasaan Arab"
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "حَضَرَ المُعَلِّمُونَ وَالطَّالِبَاتُ",
                transliteration = "Hadhara al-mu'allimuuna wath-thaalibaatu",
                translation = "Para guru laki-laki dan para siswi telah hadir",
                analysis = "المُعَلِّمُونَ adalah Jamak Mudzakkar Salim (marfu' dengan wawu). الطَّالِبَاتُ adalah Jamak Mu'annats Salim (marfu' dengan dhammah).",
                wordByWord = listOf(
                    WordAnalysis("حَضَرَ", "hadir", "Fi'il Madhi", ""),
                    WordAnalysis("المُعَلِّمُونَ", "para guru (lk)", "Fa'il (Jamak Mudzakkar Salim)", "marfu' bi wawu"),
                    WordAnalysis("وَ", "dan", "Huruf Athaf", ""),
                    WordAnalysis("الطَّالِبَاتُ", "para siswi", "Ma'thuf (Jamak Mu'annats Salim)", "marfu' bi dhammah")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("p8q1", "p8", "Bentuk Mutsanna (ganda) dari 'كِتَابٌ' saat rafa' adalah:", "", QuizType.MULTIPLE_CHOICE,
                listOf("كُتُبٌ", "كِتَابَانِ", "كِتَابُونَ", "كِتَابَاتٌ"), 1, "Mutsanna dibentuk dengan menambah انِ saat rafa': كِتَابَانِ."),
            QuizQuestion("p8q2", "p8", "Kata 'طُلَّابٌ' (para murid) termasuk jenis jamak apa?", "", QuizType.MULTIPLE_CHOICE,
                listOf("Jamak Mudzakkar Salim", "Jamak Mu'annats Salim", "Jamak Taksir", "Isim Mutsanna"), 2, "طُلَّابٌ berubah struktur dari bentuk mufrad-nya (طَالِبٌ), sehingga disebut Jamak Taksir."),
            QuizQuestion("p8q3", "p8", "Pernyataan: Jamak Mu'annats Salim diakhiri dengan اتٌ atau اتٍ.", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 0, "Benar! Contohnya مُسْلِمَاتٌ (saat rafa') dan مُسْلِمَاتٍ (saat nashab/jar)."),
            QuizQuestion("p8q4", "p8", "Dalam kalimat 'حَضَرَ الطَّالِبَانِ', bagaimana i'rab kata 'الطَّالِبَانِ'?", "حَضَرَ الطَّالِبَانِ", QuizType.GUESS_IRAB,
                listOf("Fa'il, marfu' dengan Alif (Mutsanna)", "Fa'il, marfu' dengan Dhammah", "Maf'ul Bih, manshub", "Jamak Mudzakkar Salim"),
                0, "الطَّالِبَانِ adalah Isim Mutsanna (2 murid), tanda rafa'-nya adalah huruf Alif.")
        )
    )

    private fun lessonIsimDhamir() = Lesson(
        id = "p9",
        levelId = "pemula",
        title = "Isim Dhamir (Kata Ganti)",
        titleAr = "الضمائر",
        order = 9,
        summary = "Mengenal kata ganti orang dalam bahasa Arab: Dhamir Munfashil (terpisah), Muttashil (bersambung), dan Mustatir (tersembunyi).",
        sections = listOf(
            LessonSection(
                title = "Dhamir Munfashil (الضمير المنفصل)",
                content = "Dhamir Munfashil adalah kata ganti yang berdiri sendiri (tidak bersambung dengan kata lain):\n\n• Orang ke-3 (Ghaib): هُوَ (dia lk), هُمَا (mereka berdua), هُمْ (mereka lk), هِيَ (dia pr), هُنَّ (mereka pr)\n• Orang ke-2 (Mukhathab): أَنْتَ (kamu lk), أَنْتُمَا (kalian berdua), أَنْتُمْ (kalian lk), أَنْتِ (kamu pr), أَنْتُنَّ (kalian pr)\n• Orang ke-1 (Mutakallim): أَنَا (saya), نَحْنُ (kami/kita)",
                arabicText = "هُوَ - هُمَا - هُمْ | هِيَ - هُمَا - هُنَّ | أَنْتَ - أَنْتِ - أَنَا - نَحْنُ",
                highlight = "Semua Dhamir hukumnya Mabni (harakat akhirnya tetap)"
            ),
            LessonSection(
                title = "Dhamir Muttashil & Mustatir",
                content = "1. Dhamir Muttashil (الضمير المتصل): kata ganti yang menempel di akhir kata.\n   • Pada Isim (kepemilikan): كِتَابُهُ (bukunya), كِتَابُكَ (bukumu), كِتَابِي (bukuku)\n   • Pada Fi'il (subjek/objek): كَتَبْتُ (saya menulis), نَصَرَهُ (dia menolongnya)\n   • Pada Huruf Jar: فِيهِ (di dalamnya), لَكَ (untukmu)\n\n2. Dhamir Mustatir (الضمير المستتر): kata ganti yang tersembunyi di dalam fi'il.\n   Contoh: اِقْرَأْ! (Bacalah!) → Fa'il-nya tersembunyi, takdirnya أَنْتَ (kamu).",
                highlight = "Dhamir Muttashil pada Isim selalu berposisi sebagai Mudhaf Ilaih"
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "أَنَا طَالِبٌ وَكِتَابِي جَدِيدٌ",
                transliteration = "Ana thaalibun wa kitaabii jadiidun",
                translation = "Saya seorang murid dan buku saya baru",
                analysis = "أَنَا adalah Dhamir Munfashil (Mubtada). Huruf ي pada كِتَابِي adalah Dhamir Muttashil (Mudhaf Ilaih).",
                wordByWord = listOf(
                    WordAnalysis("أَنَا", "saya", "Dhamir Munfashil (Mubtada)", "mabni fi mahalli raf'in"),
                    WordAnalysis("طَالِبٌ", "seorang murid", "Khabar", "marfu' bi dhammah"),
                    WordAnalysis("وَ", "dan", "Huruf Athaf", ""),
                    WordAnalysis("كِتَابِـ", "buku", "Mubtada + Mudhaf", "marfu' muqaddar"),
                    WordAnalysis("ي", "-ku", "Dhamir Muttashil (Mudhaf Ilaih)", "mabni fi mahalli jarrin"),
                    WordAnalysis("جَدِيدٌ", "baru", "Khabar", "marfu' bi dhammah")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("p9q1", "p9", "Pada kata 'بَيْتُكَ' (rumahmu), huruf 'كَ' termasuk jenis dhamir:", "", QuizType.MULTIPLE_CHOICE,
                listOf("Dhamir Munfashil", "Dhamir Muttashil", "Dhamir Mustatir", "Bukan Dhamir"), 1, "كَ menempel langsung di akhir isim بَيْتُ, sehingga disebut Dhamir Muttashil."),
            QuizQuestion("p9q2", "p9", "Dalam kalimat 'اُكْتُبْ' (Tulislah!), di mana posisi kata ganti (subjeknya)?", "", QuizType.MULTIPLE_CHOICE,
                listOf("Munfashil", "Muttashil", "Mustatir (tersembunyi: أَنْتَ)", "Tidak ada subjek"), 2, "Pada fi'il amr seperti اُكْتُبْ, fa'ilnya berupa Dhamir Mustatir yang ditakdirkan sebagai أَنْتَ."),
            QuizQuestion("p9q3", "p9", "Pernyataan: Semua Dhamir (kata ganti) hukumnya Mabni.", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 0, "Benar! Seluruh Dhamir baik Munfashil maupun Muttashil hukumnya Mabni."),
            QuizQuestion("p9q4", "p9", "Susun kalimat: 'Saya seorang murid'", "", QuizType.ARRANGE_SENTENCE,
                listOf("أَنَا", "طَالِبٌ"), 0, "أَنَا (Dhamir Munfashil sebagai Mubtada) + طَالِبٌ (Khabar).")
        )
    )

    private fun lessonMurabMabni() = Lesson(
        id = "p10",
        levelId = "pemula",
        title = "Mu'rab dan Mabni",
        titleAr = "المعرب والمبني",
        order = 10,
        summary = "Memahami perbedaan kata yang harakat akhirnya berubah (Mu'rab) dan yang selalu tetap (Mabni).",
        sections = listOf(
            LessonSection(
                title = "Apa itu Mu'rab (المعرب)?",
                content = "Mu'rab adalah kata yang keadaan/harakat akhirnya dapat berubah sesuai posisinya dalam kalimat (karena pengaruh amil).\n\nContoh pada kata مُحَمَّدٌ:\n• جَاءَ مُحَمَّدٌ (Rafa' — dhammah)\n• رَأَيْتُ مُحَمَّدًا (Nashab — fathah)\n• مَرَرْتُ بِمُحَمَّدٍ (Jar — kasrah)\n\nSebagian besar Isim dan Fi'il Mudhari' adalah Mu'rab.",
                arabicText = "المُعْرَبُ: مَا يَتَغَيَّرُ آخِرُهُ بِتَغَيُّرِ العَوَامِلِ",
                highlight = "Mu'rab = akhir kata berubah sesuai kedudukan kalimat"
            ),
            LessonSection(
                title = "Apa itu Mabni (المبني)?",
                content = "Mabni adalah kata yang harakat akhirnya selalu tetap, di posisi mana pun ia berada.\n\nKata-kata yang selalu Mabni:\n1. Semua Huruf (مِنْ، فِي، وَ، إِنَّ)\n2. Fi'il Madhi (كَتَبَ، ذَهَبَ) dan Fi'il Amr (اِقْرَأْ)\n3. Sebagian Isim: Dhamir (هُوَ، أَنَا), Isim Isyarah (هَذَا، ذَلِكَ), Isim Maushul (الَّذِي), Isim Istifham/Tanya (مَنْ، مَا، أَيْنَ), dan Isim Syarat.\n\nContoh: هَذَا طَالِبٌ | رَأَيْتُ هَذَا | مَرَرْتُ بِهَذَا → هَذَا tetap berakhiran sukun/alif.",
                arabicText = "المَبْنِيُّ: مَا يَلْزَمُ آخِرُهُ حَالَةً وَاحِدَةً",
                highlight = "Mabni = akhir kata tetap, tidak berubah oleh amil"
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "ذَهَبَ هَذَا الطَّالِبُ إِلَى المَدْرَسَةِ",
                transliteration = "Dzahaba haadzaa ath-thaalibu ilal madrasati",
                translation = "Murid ini telah pergi ke sekolah",
                analysis = "ذَهَبَ (Fi'il Madhi), هَذَا (Isim Isyarah), dan إِلَى (Huruf Jar) adalah Mabni. Sedangkan الطَّالِبُ dan المَدْرَسَةِ adalah Mu'rab.",
                wordByWord = listOf(
                    WordAnalysis("ذَهَبَ", "telah pergi", "Fi'il Madhi (Mabni)", "mabni 'alal fath"),
                    WordAnalysis("هَذَا", "ini", "Isim Isyarah (Mabni)", "mabni fi mahalli raf'in"),
                    WordAnalysis("الطَّالِبُ", "murid", "Badal (Mu'rab)", "marfu' bi dhammah"),
                    WordAnalysis("إِلَى", "ke", "Huruf Jar (Mabni)", "mabni 'alas sukun"),
                    WordAnalysis("المَدْرَسَةِ", "sekolah", "Isim Majrur (Mu'rab)", "majrur bi kasrah")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("p10q1", "p10", "Manakah kelompok kata yang semuanya Mabni?", "", QuizType.MULTIPLE_CHOICE,
                listOf("Isim Mufrad dan Jamak Taksir", "Semua Huruf, Fi'il Madhi, dan Fi'il Amr", "Fi'il Mudhari' dan Mubtada", "Fa'il dan Maf'ul Bih"),
                1, "Semua Huruf, semua Fi'il Madhi, dan semua Fi'il Amr hukumnya selalu Mabni."),
            QuizQuestion("p10q2", "p10", "Pada kalimat 'مَرَرْتُ بِهَذَا الرَّجُلِ', mengapa 'هَذَا' tidak berubah menjadi 'هَذِي' meski didahului huruf jar بِ?", "", QuizType.MULTIPLE_CHOICE,
                listOf("Karena ia Fi'il", "Karena ia Nakirah", "Karena Isim Isyarah hukumnya Mabni", "Karena salah tulis"),
                2, "هَذَا adalah Isim Isyarah yang hukumnya Mabni, sehingga bentuk akhirnya tetap meski berada di posisi jar."),
            QuizQuestion("p10q3", "p10", "Pernyataan: Fi'il Mudhari' yang tidak bersambung dengan nun taukid/nun niswah hukum asalnya adalah Mu'rab.", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 0, "Benar! Fi'il Mudhari' bisa berubah akhirnya (يَكْتُبُ / لَنْ يَكْتُبَ / لَمْ يَكْتُبْ)."),
            QuizQuestion("p10q4", "p10", "Dalam kalimat 'ذَهَبَ مُحَمَّدٌ', apa status kata 'ذَهَبَ'?", "ذَهَبَ مُحَمَّدٌ", QuizType.GUESS_IRAB,
                listOf("Fi'il Madhi, Mabni 'alal fath", "Fi'il Mudhari', Mu'rab", "Isim, Marfu'", "Huruf, Mabni"),
                0, "ذَهَبَ adalah Fi'il Madhi, dan semua Fi'il Madhi hukumnya Mabni.")
        )
    )

    // ==================== LEVEL MENENGAH ====================
    private fun levelMenengah(): Level = Level(
        id = "menengah",
        type = LevelType.MENENGAH,
        title = "Menengah",
        titleAr = "المتوسط",
        description = "I'rab, kedudukan kata dalam kalimat, dan hubungan antar kata.",
        icon = "📖",
        lessons = listOf(
            lessonIrab(),
            lessonRafaNashabJarJazm(),
            lessonMubtadaKhabar(),
            lessonFailMaful(),
            lessonNaatManut(),
            lessonIdhafah(),
            lessonBadal(),
            lessonTaukid(),
            lessonMathuf(),
            lessonIrabFariyah(),
            lessonNaibulFail(),
            lessonHurufJarMajrurat(),
            lessonNawashibJawazim()
        ),
        requiredLevel = "pemula"
    )

    private fun lessonIrab() = Lesson(
        id = "m1",
        levelId = "menengah",
        title = "I'rab (الإعراب)",
        titleAr = "الإعراب",
        order = 1,
        summary = "Memahami konsep I'rab: perubahan akhir kata yang menentukan kedudukannya dalam kalimat.",
        sections = listOf(
            LessonSection(
                title = "Apa itu I'rab?",
                content = "I'rab (الإعراب) adalah perubahan harakat pada akhir kata karena perbedaan faktor ('amil) yang masuk padanya. I'rab inilah inti dari ilmu Nahwu.\n\nKata yang bisa berubah akhirannya disebut MU'RAB (معرب).\nKata yang tidak berubah disebut MABNI (مبني).\n\nContoh kata mu'rab: الطَّالِبُ → الطَّالِبَ → الطَّالِبِ\n(berubah: dhammah → fathah → kasrah)",
                arabicText = "الإِعْرَابُ: تَغَيُّرُ أَوَاخِرِ الكَلِمِ لِاخْتِلَافِ العَوَامِلِ الدَّاخِلَةِ عَلَيْهَا",
                highlight = "I'rab = perubahan akhir kata karena faktor yang berbeda"
            ),
            LessonSection(
                title = "4 Jenis I'rab",
                content = "1. Rafa' (الرفع) — tandanya dhammah ُ\n   Posisi: Fa'il, Mubtada, Khabar, dll.\n\n2. Nashab (النصب) — tandanya fathah َ\n   Posisi: Maf'ul bih, Khabar inna, dll.\n\n3. Jar (الجر) — tandanya kasrah ِ\n   Posisi: Setelah huruf jar, Mudhaf ilaih, dll.\n\n4. Jazm (الجزم) — tandanya sukun ْ\n   Khusus untuk Fi'il Mudhari'"
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "جَاءَ الطَّالِبُ ← رَأَيْتُ الطَّالِبَ ← مَرَرْتُ بِالطَّالِبِ",
                transliteration = "Jaa'a ath-thaalibu / Ra'aytu ath-thaaliba / Marartu bith-thaalibi",
                translation = "Murid datang / Saya melihat murid / Saya melewati murid",
                analysis = "Perhatikan kata الطالب berubah: الطالبُ (rafa'/dhammah karena fa'il), الطالبَ (nashab/fathah karena maf'ul), الطالبِ (jar/kasrah karena didahului huruf jar بِ).",
                wordByWord = listOf(
                    WordAnalysis("الطَّالِبُ", "murid (subjek)", "Fa'il", "marfu' bi dhammah"),
                    WordAnalysis("الطَّالِبَ", "murid (objek)", "Maf'ul Bih", "manshub bi fathah"),
                    WordAnalysis("بِالطَّالِبِ", "dengan murid", "Jar + Majrur", "majrur bi kasrah")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("m1q1", "m1", "I'rab adalah...", "", QuizType.MULTIPLE_CHOICE,
                listOf("Harakat pertama kata", "Perubahan akhir kata karena faktor berbeda", "Jenis huruf", "Cara menulis Arab"),
                1, "I'rab adalah perubahan yang terjadi pada akhir kata karena perbedaan 'amil (faktor) yang masuk padanya."),
            QuizQuestion("m1q2", "m1", "Berapa jenis I'rab?", "", QuizType.MULTIPLE_CHOICE,
                listOf("2 jenis", "3 jenis", "4 jenis", "5 jenis"), 2, "Ada 4 jenis I'rab: Rafa', Nashab, Jar, dan Jazm."),
            QuizQuestion("m1q3", "m1", "Tanda Jar adalah...", "", QuizType.MULTIPLE_CHOICE,
                listOf("Dhammah", "Fathah", "Kasrah", "Sukun"), 2, "Tanda asli Jar adalah kasrah (ِ)."),
            QuizQuestion("m1q4", "m1", "Pernyataan: I'rab Jazm hanya berlaku untuk Isim, bukan Fi'il.", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 1, "Salah. Jazm hanya khusus untuk Fi'il Mudhari', sedangkan Jar hanya khusus untuk Isim.")
        )
    )

    private fun lessonRafaNashabJarJazm() = Lesson(
        id = "m2",
        levelId = "menengah",
        title = "Rafa', Nashab, Jar, Jazm",
        titleAr = "الرفع والنصب والجر والجزم",
        order = 2,
        summary = "Detail tanda-tanda asli dan pengganti untuk setiap jenis i'rab.",
        sections = listOf(
            LessonSection(
                title = "Tanda Asli & Pengganti",
                content = "RAFA' (الرفع):\n• Tanda asli: Dhammah (ُ) → الطَّالِبُ\n• Pengganti: Waw (و) untuk jamak mudzakkar salim → المُسْلِمُونَ\n• Pengganti: Alif (ا) untuk asma'ul khomsah → أَبُوكَ\n• Pengganti: Tsubutul Nun untuk af'al khomsah → يَكْتُبُونَ\n\nNASHAB (النصب):\n• Tanda asli: Fathah (َ) → الطَّالِبَ\n• Pengganti: Ya' (ي) untuk jamak mudzakkar salim → المُسْلِمِينَ\n• Pengganti: Alif (ا) untuk asma'ul khomsah → أَبَاكَ\n• Pengganti: Kasrah (ِ) untuk jamak muannats salim → المُسْلِمَاتِ\n• Pengganti: Hadzful Nun untuk af'al khomsah → يَكْتُبُوا",
                highlight = "Rafa' (dhammah/waw/alif/nun) & Nashab (fathah/ya'/alif/kasrah/hapus nun)"
            ),
            LessonSection(
                title = "Tanda Jar dan Jazm",
                content = "JAR (الجر) — khusus Isim:\n• Tanda asli: Kasrah (ِ) → الطَّالِبِ\n• Pengganti: Ya' (ي) untuk mutsanna & jamak mudzakkar salim → المُسْلِمِينَ\n• Pengganti: Fathah (َ) untuk isim ghairu munsharif → مَسَاجِدَ\n\nJAZM (الجزم) — khusus Fi'il Mudhari':\n• Tanda asli: Sukun (ْ) → لَمْ يَكْتُبْ\n• Pengganti: Hadzful Nun → لَمْ يَكْتُبُوا\n• Pengganti: Hadzful huruf illah → لَمْ يَرْمِ",
                highlight = "Jar khusus Isim, Jazm khusus Fi'il Mudhari'"
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "المُسْلِمُونَ يُصَلُّونَ فِي المَسْجِدِ",
                transliteration = "Al-muslimuuna yushalluna fil masjidi",
                translation = "Orang-orang Muslim shalat di masjid",
                analysis = "المسلمون: marfu' dengan waw (jamak mudzakkar salim). يصلّون: marfu' dengan tsubutul nun (af'al khomsah). المسجد: majrur dengan kasrah (setelah في).",
                wordByWord = listOf(
                    WordAnalysis("المُسْلِمُونَ", "orang-orang Muslim", "Mubtada", "marfu' bi wawu"),
                    WordAnalysis("يُصَلُّونَ", "mereka shalat", "Fi'il Mudhari' + Fa'il (Khabar)", "marfu' bi tsubutun nun"),
                    WordAnalysis("فِي", "di", "Huruf Jar", ""),
                    WordAnalysis("المَسْجِدِ", "masjid", "Isim Majrur", "majrur bi kasrah")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("m2q1", "m2", "Tanda rafa' untuk jamak mudzakkar salim adalah...", "", QuizType.MULTIPLE_CHOICE,
                listOf("Dhammah", "Waw (و)", "Alif (ا)", "Fathah"), 1, "Jamak mudzakkar salim di-rafa'-kan dengan Waw, seperti المسلمُونَ."),
            QuizQuestion("m2q2", "m2", "Tanda nashab jamak muannats salim adalah...", "", QuizType.MULTIPLE_CHOICE,
                listOf("Fathah", "Kasrah", "Ya'", "Waw"), 1, "Jamak muannats salim di-nashab-kan dengan Kasrah sebagai pengganti Fathah, seperti المسلماتِ."),
            QuizQuestion("m2q3", "m2", "'لَمْ يَذْهَبْ' — tanda jazmnya adalah:", "", QuizType.MULTIPLE_CHOICE,
                listOf("Dhammah", "Fathah", "Kasrah", "Sukun"), 3, "Tanda jazm asli adalah sukun (ْ), terlihat pada يذهبْ."),
            QuizQuestion("m2q4", "m2", "Dalam kalimat 'رَأَيْتُ المُسْلِمِينَ', tanda nashab kata 'المُسْلِمِينَ' adalah:", "رَأَيْتُ المُسْلِمِينَ", QuizType.GUESS_IRAB,
                listOf("Fathah", "Huruf Ya' (ي)", "Kasrah", "Huruf Wawu"),
                1, "المُسْلِمِينَ adalah Jamak Mudzakkar Salim dalam posisi Maf'ul Bih (manshub), tanda nashabnya adalah Ya'.")
        )
    )

    private fun lessonMubtadaKhabar() = Lesson(
        id = "m3",
        levelId = "menengah",
        title = "Mubtada dan Khabar",
        titleAr = "المبتدأ والخبر",
        order = 3,
        summary = "Dua pilar utama Jumlah Ismiyah: Mubtada (subjek) dan Khabar (predikat).",
        sections = listOf(
            LessonSection(
                title = "Mubtada (المبتدأ)",
                content = "Mubtada adalah isim marfu' yang terletak di awal jumlah ismiyah. Ia menjadi pokok pembicaraan.\n\nSyarat Mubtada:\n• Harus berupa Isim (bukan fi'il/huruf)\n• Harus Ma'rifah (dikenal/jelas)\n• Hukum i'rabnya: Marfu' (rafa')\n\nContoh: الطَّالِبُ مُجْتَهِدٌ → الطالب = Mubtada (marfu' bi dhammah)",
                arabicText = "المُبْتَدَأُ: اسْمٌ مَرْفُوعٌ فِي أَوَّلِ الجُمْلَةِ الاسْمِيَّةِ"
            ),
            LessonSection(
                title = "Khabar (الخبر)",
                content = "Khabar adalah isim marfu' yang menyempurnakan makna mubtada. Tanpa khabar, kalimat tidak sempurna.\n\nJenis-jenis Khabar:\n1. Khabar Mufrad: satu kata → العلمُ نورٌ\n2. Khabar Jumlah Fi'liyah: berupa kalimat → الطالبُ يدرسُ\n3. Khabar Jumlah Ismiyah → الدارُ بابُها واسعٌ\n4. Khabar Syibhul Jumlah (Jar Majrur/Dharaf) → الكتابُ على المكتبِ",
                arabicText = "الخَبَرُ: هُوَ الجُزْءُ الذِي تَتِمُّ بِهِ الفَائِدَةُ مَعَ المُبْتَدَأِ"
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "العِلْمُ نَافِعٌ",
                transliteration = "Al-'ilmu naafi'un",
                translation = "Ilmu itu bermanfaat",
                analysis = "العلمُ = Mubtada (marfu' bi dhammah), نافعٌ = Khabar mufrad (marfu' bi dhammah)",
                wordByWord = listOf(
                    WordAnalysis("العِلْمُ", "ilmu", "Mubtada", "marfu' bi dhammah"),
                    WordAnalysis("نَافِعٌ", "bermanfaat", "Khabar", "marfu' bi dhammah")
                )
            ),
            LessonExample(
                arabic = "الطَّالِبُ يَقْرَأُ الكِتَابَ",
                transliteration = "Ath-thaalibu yaqra'ul kitaaba",
                translation = "Murid itu membaca buku",
                analysis = "الطالب = Mubtada. يقرأ الكتاب = Khabar berupa jumlah fi'liyah."
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("m3q1", "m3", "Mubtada harus berupa...", "", QuizType.MULTIPLE_CHOICE,
                listOf("Fi'il", "Huruf", "Isim Ma'rifah", "Apa saja"), 2, "Mubtada harus berupa Isim yang Ma'rifah (dikenal), bukan nakirah."),
            QuizQuestion("m3q2", "m3", "I'rab Mubtada dan Khabar adalah...", "", QuizType.MULTIPLE_CHOICE,
                listOf("Manshub", "Marfu'", "Majrur", "Majzum"), 1, "Mubtada dan Khabar sama-sama Marfu' (rafa')."),
            QuizQuestion("m3q3", "m3", "'الكتابُ على المكتبِ' — Khabar-nya berupa:", "", QuizType.MULTIPLE_CHOICE,
                listOf("Khabar Mufrad", "Khabar Jumlah Fi'liyah", "Khabar Syibhul Jumlah", "Bukan khabar"), 2, "'على المكتبِ' adalah Khabar Syibhul Jumlah (berupa jar majrur)."),
            QuizQuestion("m3q4", "m3", "Susun menjadi Jumlah Ismiyah: 'Ilmu itu cahaya'", "", QuizType.ARRANGE_SENTENCE,
                listOf("العِلْمُ", "نُورٌ"), 0, "Susunan Mubtada + Khabar yang benar: العِلْمُ نُورٌ."),
            QuizQuestion("m3q5", "m3", "Dalam kalimat 'البَيْتُ كَبِيرٌ', apa i'rab kata 'كَبِيرٌ'?", "البَيْتُ كَبِيرٌ", QuizType.GUESS_IRAB,
                listOf("Khabar, Marfu' bi Dhammah", "Mubtada, Marfu' bi Dhammah", "Maf'ul Bih, Manshub", "Na'at, Majrur"),
                0, "كَبِيرٌ adalah Khabar dari Mubtada البَيْتُ, sehingga Marfu' dengan tanda dhammah.")
        )
    )

    private fun lessonFailMaful() = Lesson(
        id = "m4",
        levelId = "menengah",
        title = "Fa'il dan Maf'ul Bih",
        titleAr = "الفاعل والمفعول به",
        order = 4,
        summary = "Fa'il (pelaku) dan Maf'ul Bih (objek) dalam Jumlah Fi'liyah.",
        sections = listOf(
            LessonSection(
                title = "Fa'il (الفاعل)",
                content = "Fa'il adalah isim marfu' yang melakukan pekerjaan fi'il. Fa'il selalu datang setelah fi'il.\n\nRumus: فِعْلٌ + فَاعِلٌ (+ مفعول به)\n\nContoh: كَتَبَ الطَّالِبُ → الطالبُ adalah Fa'il (marfu' bi dhammah)",
                arabicText = "الفَاعِلُ: اسْمٌ مَرْفُوعٌ يَدُلُّ عَلَى مَنْ فَعَلَ الفِعْلَ"
            ),
            LessonSection(
                title = "Maf'ul Bih (المفعول به)",
                content = "Maf'ul Bih adalah isim manshub yang dikenai pekerjaan fi'il. Ia menjawab pertanyaan 'apa?' atau 'siapa?'.\n\nContoh: كَتَبَ الطَّالِبُ الدَّرْسَ\n→ الدرسَ = Maf'ul Bih (manshub bi fathah)\n(Murid menulis pelajaran — apa yang ditulis? الدرسَ)",
                arabicText = "المَفْعُولُ بِهِ: اسْمٌ مَنْصُوبٌ وَقَعَ عَلَيْهِ فِعْلُ الفَاعِلِ"
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "فَتَحَ المُعَلِّمُ البَابَ",
                transliteration = "Fataha al-mu'allimu al-baaba",
                translation = "Guru itu membuka pintu",
                analysis = "فتح = Fi'il Madhi. المعلمُ = Fa'il (marfu'). البابَ = Maf'ul Bih (manshub).",
                wordByWord = listOf(
                    WordAnalysis("فَتَحَ", "membuka", "Fi'il Madhi", "mabni fathah"),
                    WordAnalysis("المُعَلِّمُ", "guru", "Fa'il", "marfu' bi dhammah"),
                    WordAnalysis("البَابَ", "pintu", "Maf'ul Bih", "manshub bi fathah")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("m4q1", "m4", "Fa'il hukumnya...", "", QuizType.MULTIPLE_CHOICE,
                listOf("Manshub", "Marfu'", "Majrur", "Majzum"), 1, "Fa'il selalu Marfu' (rafa')."),
            QuizQuestion("m4q2", "m4", "'أَكَلَ الوَلَدُ التُّفَّاحَةَ' — Maf'ul bih-nya:", "", QuizType.MULTIPLE_CHOICE,
                listOf("أكل", "الولدُ", "التفاحةَ", "Tidak ada"), 2, "التفاحةَ (apel) adalah maf'ul bih, manshub bi fathah."),
            QuizQuestion("m4q3", "m4", "Maf'ul Bih hukumnya...", "", QuizType.MULTIPLE_CHOICE,
                listOf("Marfu'", "Manshub", "Majrur", "Mabni"), 1, "Maf'ul Bih selalu Manshub (nashab)."),
            QuizQuestion("m4q4", "m4", "Susun kalimat: 'Guru itu menulis pelajaran'", "", QuizType.ARRANGE_SENTENCE,
                listOf("كَتَبَ", "الأُسْتَاذُ", "الدَّرْسَ"), 0, "Susunan Fi'il (كَتَبَ) + Fa'il marfu' (الأُسْتَاذُ) + Maf'ul Bih manshub (الدَّرْسَ).",
                acceptedOrders = listOf(listOf(1, 0, 2), listOf(0, 2, 1), listOf(2, 0, 1))),
            QuizQuestion("m4q5", "m4", "Pernyataan: Maf'ul Bih hukum i'rabnya adalah Marfu'.", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 1, "Salah. Maf'ul Bih (objek) selalu ber-i'rab Manshub, sedangkan yang Marfu' adalah Fa'il.")
        )
    )

    private fun lessonNaatManut() = Lesson(
        id = "m5",
        levelId = "menengah",
        title = "Na'at dan Man'ut",
        titleAr = "النعت والمنعوت",
        order = 5,
        summary = "Sifat (Na'at) dan yang disifati (Man'ut) — cara mendeskripsikan kata benda.",
        sections = listOf(
            LessonSection(
                title = "Na'at Man'ut",
                content = "Na'at (النعت) adalah kata sifat yang mengikuti Man'ut (المنعوت/yang disifati) dalam 4 hal:\n\n1. I'rab (Rafa'/Nashab/Jar)\n2. Jenis (Mudzakkar/Muannats)\n3. Jumlah (Mufrad/Mutsanna/Jamak)\n4. Ma'rifah/Nakirah\n\nContoh: جَاءَ الطَّالِبُ المُجْتَهِدُ\n(Datang murid yang rajin)\nالمجتهدُ = Na'at, mengikuti الطالبُ (Man'ut) yang marfu', mudzakkar, mufrad, ma'rifah.",
                arabicText = "النَّعْتُ تَابِعٌ يُبَيِّنُ صِفَةَ المَنْعُوتِ"
            ),
            LessonSection(
                title = "Perbedaan Na'at vs Khabar",
                content = "• Na'at + Man'ut harus SAMA dalam Ma'rifah/Nakirah:\n  البَيْتُ الكَبِيرُ (Rumah yang besar — keduanya Ma'rifah → Na'at)\n\n• Mubtada + Khabar berbeda (Mubtada Ma'rifah, Khabar Nakirah):\n  البَيْتُ كَبِيرٌ (Rumah itu besar — tanpa ال pada كَبِيرٌ → Khabar)",
                highlight = "البَيْتُ الكَبِيرُ = Na'at | البَيْتُ كَبِيرٌ = Khabar"
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "قَرَأْتُ كِتَابًا مُفِيدًا",
                transliteration = "Qara'tu kitaaban mufiidan",
                translation = "Saya membaca buku yang bermanfaat",
                analysis = "كتاباً = Man'ut (manshub, nakirah, mudzakkar, mufrad). مفيداً = Na'at, mengikuti man'ut: manshub, nakirah, mudzakkar, mufrad.",
                wordByWord = listOf(
                    WordAnalysis("قَرَأْتُ", "saya membaca", "Fi'il + Fa'il", ""),
                    WordAnalysis("كِتَابًا", "buku", "Maf'ul bih (Man'ut)", "manshub bi fathah"),
                    WordAnalysis("مُفِيدًا", "bermanfaat", "Na'at", "manshub bi fathah")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("m5q1", "m5", "Na'at harus mengikuti Man'ut dalam hal...", "", QuizType.MULTIPLE_CHOICE,
                listOf("Hanya i'rab", "I'rab dan jenis saja", "I'rab, jenis, jumlah, dan definisi", "Hanya makna"), 2, "Na'at mengikuti Man'ut dalam 4 hal: i'rab, jenis, jumlah, dan ma'rifah/nakirah."),
            QuizQuestion("m5q2", "m5", "'المدرسةُ الكبيرةُ' — Na'at-nya:", "", QuizType.MULTIPLE_CHOICE,
                listOf("المدرسة", "الكبيرة", "Keduanya", "Tidak ada"), 1, "الكبيرةُ adalah Na'at dari المدرسةُ (Man'ut)."),
            QuizQuestion("m5q3", "m5", "Pernyataan: Na'at harus selalu mengikuti Man'ut dalam jenis (Mudzakkar/Mu'annats).", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 0, "Benar! Jika Man'ut mu'annats seperti المَدْرَسَةُ, maka Na'at juga mu'annats seperti الكَبِيرَةُ."),
            QuizQuestion("m5q4", "m5", "Susun frasa sifat: 'Buku yang baru itu'", "", QuizType.ARRANGE_SENTENCE,
                listOf("الكِتَابُ", "الجَدِيدُ"), 0, "Man'ut (الكِتَابُ) didahulukan lalu diikuti Na'at (الجَدِيدُ), keduanya ber-ال dan marfu'.")
        )
    )

    private fun lessonIdhafah() = Lesson(
        id = "m6",
        levelId = "menengah",
        title = "Idhafah",
        titleAr = "الإضافة",
        order = 6,
        summary = "Hubungan kepemilikan antara dua isim (Mudhaf dan Mudhaf Ilaih).",
        sections = listOf(
            LessonSection(
                title = "Apa itu Idhafah?",
                content = "Idhafah (الإضافة) adalah penyandaran satu isim kepada isim lainnya. Isim pertama disebut Mudhaf, isim kedua disebut Mudhaf Ilaih.\n\nAturan penting:\n• Mudhaf: TIDAK boleh bertanwin dan TIDAK boleh ber-ال\n• Mudhaf Ilaih: Selalu MAJRUR (kasrah)\n\nContoh: كِتَابُ الطَّالِبِ (buku milik murid)\nكتابُ = Mudhaf (tanpa tanwin)\nالطالبِ = Mudhaf Ilaih (majrur bi kasrah)",
                arabicText = "الإضَافَةُ: نِسْبَةُ اسْمٍ إِلَى اسْمٍ آخَرَ",
                highlight = "Mudhaf tanpa tanwin + Mudhaf Ilaih majrur"
            ),
            LessonSection(
                title = "Hapusnya Nun pada Mutsanna & Jamak",
                content = "Selain tidak bertanwin dan tidak ber-ال, jika Mudhaf berbentuk Mutsanna atau Jamak Mudzakkar Salim, maka huruf NUN di akhirnya wajib dibuang:\n\n• كِتَابَانِ + الطَّالِبِ ← كِتَابَا الطَّالِبِ (dua buku milik murid)\n• مُعَلِّمُونَ + المَدْرَسَةِ ← مُعَلِّمُو المَدْرَسَةِ (para guru sekolah)",
                highlight = "Nun Mutsanna dan Jamak Mudzakkar Salim dibuang saat menjadi Mudhaf"
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "بَابُ المَسْجِدِ كَبِيرٌ",
                transliteration = "Baabu al-masjidi kabiirun",
                translation = "Pintu masjid itu besar",
                analysis = "بابُ = Mudhaf (tanpa tanwin, marfu' karena mubtada). المسجدِ = Mudhaf Ilaih (majrur bi kasrah).",
                wordByWord = listOf(
                    WordAnalysis("بَابُ", "pintu", "Mudhaf/Mubtada", "marfu' bi dhammah"),
                    WordAnalysis("المَسْجِدِ", "masjid", "Mudhaf Ilaih", "majrur bi kasrah"),
                    WordAnalysis("كَبِيرٌ", "besar", "Khabar", "marfu' bi dhammah")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("m6q1", "m6", "Mudhaf Ilaih hukum i'rabnya...", "", QuizType.MULTIPLE_CHOICE,
                listOf("Marfu'", "Manshub", "Majrur", "Majzum"), 2, "Mudhaf Ilaih selalu Majrur."),
            QuizQuestion("m6q2", "m6", "Mudhaf tidak boleh...", "", QuizType.MULTIPLE_CHOICE,
                listOf("Dibaca marfu'", "Bertanwin dan ber-ال", "Menjadi subjek", "Berharakat"), 1, "Mudhaf tidak boleh bertanwin dan tidak boleh memiliki ال."),
            QuizQuestion("m6q3", "m6", "Pernyataan: Mudhaf Ilaih selalu ber-i'rab Majrur.", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 0, "Benar! Mudhaf Ilaih wajib majrur (tanda aslinya kasrah)."),
            QuizQuestion("m6q4", "m6", "Susun frasa Idhafah: 'Pintu masjid'", "", QuizType.ARRANGE_SENTENCE,
                listOf("بَابُ", "المَسْجِدِ"), 0, "بَابُ (Mudhaf, tanpa tanwin dan tanpa ال) + المَسْجِدِ (Mudhaf Ilaih, majrur).")
        )
    )

    private fun lessonBadal() = Lesson(
        id = "m7",
        levelId = "menengah",
        title = "Badal",
        titleAr = "البدل",
        order = 7,
        summary = "Badal: kata pengganti yang menjelaskan kata sebelumnya (Mubdal Minhu).",
        sections = listOf(
            LessonSection(
                title = "Pengertian Badal",
                content = "Badal (البدل) adalah tabi' (pengikut) yang dimaksudkan sebenarnya dari hukum, bukan kata yang digantikannya (Mubdal Minhu).\n\nJenis-jenis Badal:\n1. Badal Kul min Kul (بدل كل من كل): Pengganti keseluruhan\n   رَأَيْتُ أَخَاكَ مُحَمَّدًا (Saya melihat saudaramu Muhammad)\n\n2. Badal Ba'dh min Kul (بدل بعض من كل): Sebagian dari keseluruhan\n   أَكَلْتُ الرَّغِيفَ ثُلُثَهُ (Saya makan roti, sepertiganya)\n\n3. Badal Isytimal: Bagian tak terpisah\n   أَعْجَبَنِي الطَّالِبُ عِلْمُهُ (Murid itu kagumkan aku, ilmunya)"
            ),
            LessonSection(
                title = "Syarat Dhamir pada Badal Ba'dh & Isytimal",
                content = "Pada Badal Ba'dh min Kul dan Badal Isytimal, wajib ada dhamir yang kembali kepada Mubdal Minhu (sesuai jenis dan jumlahnya):\n• قَرَأْتُ الكِتَابَ نِصْفَهُ (هُ kembali ke الكِتَابَ)\n• نَفَعَنِي الأُسْتَاذُ عِلْمُهُ (هُ kembali ke الأُسْتَاذُ)",
                highlight = "Badal Ba'dh & Isytimal wajib mengandung dhamir penghubung"
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "جَاءَ الخَلِيفَةُ عُمَرُ",
                transliteration = "Jaa'al khaliifatu 'Umaru",
                translation = "Khalifah Umar datang",
                analysis = "عمرُ = Badal Kul min Kul dari الخليفةُ. Mengikuti i'rabnya: marfu'.",
                wordByWord = listOf(
                    WordAnalysis("جَاءَ", "datang", "Fi'il Madhi", "mabni 'alal fath"),
                    WordAnalysis("الخَلِيفَةُ", "khalifah", "Fa'il (Mubdal Minhu)", "marfu' bi dhammah"),
                    WordAnalysis("عُمَرُ", "Umar", "Badal Kul min Kul", "marfu' bi dhammah")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("m7q1", "m7", "Badal mengikuti Mubdal Minhu dalam hal...", "", QuizType.MULTIPLE_CHOICE,
                listOf("I'rab saja", "I'rab", "Jenis saja", "Tidak mengikuti"), 1, "Badal mengikuti Mubdal Minhu dalam i'rabnya (rafa'/nashab/jar)."),
            QuizQuestion("m7q2", "m7", "Pada kalimat 'أَكَلْتُ الرَّغِيفَ ثُلُثَهُ', kata 'ثُلُثَهُ' adalah jenis badal:", "", QuizType.GUESS_IRAB,
                listOf("Badal Kul min Kul", "Badal Ba'dh min Kul", "Badal Isytimal", "Na'at"),
                1, "ثُلُثَهُ (sepertiganya) adalah bagian fisik dari keseluruhan roti, sehingga disebut Badal Ba'dh min Kul."),
            QuizQuestion("m7q3", "m7", "Pernyataan: Pada kalimat 'نَفَعَنِي الأُسْتَاذُ عِلْمُهُ', kata 'عِلْمُهُ' adalah Badal Isytimal.", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 0, "Benar! Ilmu adalah sifat/kandungan non-fisik yang dimiliki oleh Ustadz."),
            QuizQuestion("m7q4", "m7", "Susun kalimat: 'Khalifah Umar telah datang'", "", QuizType.ARRANGE_SENTENCE,
                listOf("جَاءَ", "الخَلِيفَةُ", "عُمَرُ"), 0, "جَاءَ (Fi'il) + الخَلِيفَةُ (Fa'il/Mubdal Minhu) + عُمَرُ (Badal Kul min Kul).",
                acceptedOrders = listOf(listOf(1, 2, 0), listOf(0, 2, 1), listOf(2, 1, 0)))
        )
    )

    private fun lessonTaukid() = Lesson(
        id = "m8",
        levelId = "menengah",
        title = "Taukid",
        titleAr = "التوكيد",
        order = 8,
        summary = "Taukid: penguat makna kata yang ditekankan (Mu'akkad).",
        sections = listOf(
            LessonSection(
                title = "Taukid Lafzhi dan Ma'nawi",
                content = "Taukid (التوكيد) berfungsi menguatkan makna kata sebelumnya (Mu'akkad).\n\n1. Taukid Lafzhi (توكيد لفظي): Mengulang kata yang sama\n   جَاءَ مُحَمَّدٌ مُحَمَّدٌ (Muhammad telah datang, Muhammad!)\n\n2. Taukid Ma'nawi (توكيد معنوي): Menggunakan kata penguat khusus\n   Kata penguat: نَفْس (diri), عَيْن (mata/diri), كُلّ (semua), جَمِيع (seluruh), عَامَّة (umum)\n   جَاءَ المُدِيرُ نَفْسُهُ (Direktur itu sendiri yang datang)"
            ),
            LessonSection(
                title = "Syarat Taukid Ma'nawi",
                content = "Kata penguat Taukid Ma'nawi (نفس، عين، كل، جميع) wajib bersambung dengan Dhamir yang sesuai dengan Mu'akkad-nya:\n• المُدِيرُ نَفْسُهُ (tunggal lk → هُ)\n• الطُّلَّابُ كُلُّهُمْ (jamak lk → هُمْ)\n• الطَّالِبَاتُ كُلُّهُنَّ (jamak pr → هُنَّ)",
                highlight = "Taukid Ma'nawi wajib mengandung dhamir yang merujuk ke Mu'akkad"
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "حَضَرَ الطُّلَّابُ كُلُّهُمْ",
                transliteration = "Hadhara ath-thullabu kulluhum",
                translation = "Para murid hadir semuanya",
                analysis = "كلُّهم = Taukid Ma'nawi dari الطلابُ. Marfu' mengikuti i'rab mu'akkad-nya.",
                wordByWord = listOf(
                    WordAnalysis("حَضَرَ", "hadir", "Fi'il Madhi", "mabni 'alal fath"),
                    WordAnalysis("الطُّلَّابُ", "para murid", "Fa'il (Mu'akkad)", "marfu' bi dhammah"),
                    WordAnalysis("كُلُّهُمْ", "semuanya", "Taukid Ma'nawi + Dhamir", "marfu' bi dhammah")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("m8q1", "m8", "Taukid Ma'nawi menggunakan kata khusus seperti...", "", QuizType.MULTIPLE_CHOICE,
                listOf("في، من، إلى", "نفس، عين، كل", "هذا، ذلك", "الذي، التي"), 1, "Kata penguat taukid ma'nawi: نفس، عين، كل، جميع، عامة."),
            QuizQuestion("m8q2", "m8", "Pernyataan: Taukid wajib mengikuti i'rab kata yang dikuatkan (Mu'akkad).", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 0, "Benar! Karena Taukid termasuk Tawabi' yang selalu mengikuti i'rab kata sebelumnya."),
            QuizQuestion("m8q3", "m8", "Pada kalimat 'جَاءَ الأُسْتَاذُ الأُسْتَاذُ', pengulangan kata kedua disebut:", "", QuizType.MULTIPLE_CHOICE,
                listOf("Taukid Ma'nawi", "Taukid Lafzhi", "Badal", "Na'at"), 1, "Mengulang lafaz yang sama secara langsung disebut Taukid Lafzhi."),
            QuizQuestion("m8q4", "m8", "Susun kalimat: 'Para murid hadir semuanya'", "", QuizType.ARRANGE_SENTENCE,
                listOf("حَضَرَ", "الطُّلَّابُ", "كُلُّهُمْ"), 0, "حَضَرَ (Fi'il) + الطُّلَّابُ (Fa'il) + كُلُّهُمْ (Taukid Ma'nawi marfu').")
        )
    )

    private fun lessonMathuf() = Lesson(
        id = "m9",
        levelId = "menengah",
        title = "Ma'thuf dan Athaf",
        titleAr = "المعطوف والعطف",
        order = 9,
        summary = "Kata sambung (Huruf Athaf) dan kata yang disambungkan (Ma'thuf).",
        sections = listOf(
            LessonSection(
                title = "Athaf (العطف)",
                content = "Athaf adalah menghubungkan dua kata/kalimat dengan huruf athaf. Ma'thuf mengikuti i'rab Ma'thuf 'Alaih.\n\nHuruf Athaf utama:\n• وَ (dan)\n• فَ (lalu/berurutan langsung)\n• ثُمَّ (kemudian — ada jeda waktu)\n• أَوْ (atau)\n• لَا (bukan/tidak)\n• بَلْ (bahkan/tetapi)\n• لَكِنْ (akan tetapi)"
            ),
            LessonSection(
                title = "Contoh Penerapan & Perbedaan Makna",
                content = "• جَاءَ مُحَمَّدٌ وَعَلِيٌّ (Muhammad dan Ali datang — bersamaan)\n• دَخَلَ الأُسْتَاذُ فَالتَّلَامِيذُ (Ustadz masuk lalu langsung disusul murid)\n• دَخَلَ الأُسْتَاذُ ثُمَّ المُدِيرُ (Ustadz masuk kemudian selang beberapa waktu Kepala Sekolah masuk)",
                highlight = "وَ = bersama | فَ = langsung menyusul | ثُمَّ = ada jeda"
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "قَرَأْتُ القُرْآنَ وَالحَدِيثَ",
                transliteration = "Qara'tu al-Qur'aana wal hadiitsa",
                translation = "Saya membaca Al-Quran dan Hadits",
                analysis = "القرآنَ = Ma'thuf 'Alaih (manshub). و = Huruf Athaf. الحديثَ = Ma'thuf (manshub, mengikuti القرآن).",
                wordByWord = listOf(
                    WordAnalysis("قَرَأْتُ", "saya membaca", "Fi'il + Fa'il", ""),
                    WordAnalysis("القُرْآنَ", "Al-Quran", "Maf'ul bih", "manshub"),
                    WordAnalysis("وَ", "dan", "Huruf Athaf", ""),
                    WordAnalysis("الحَدِيثَ", "Hadits", "Ma'thuf", "manshub")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("m9q1", "m9", "Ma'thuf mengikuti Ma'thuf 'Alaih dalam:", "", QuizType.MULTIPLE_CHOICE,
                listOf("Makna saja", "I'rab", "Huruf saja", "Tidak mengikuti"), 1, "Ma'thuf wajib mengikuti i'rab Ma'thuf 'Alaih."),
            QuizQuestion("m9q2", "m9", "Manakah yang bukan Huruf Athaf?", "", QuizType.MULTIPLE_CHOICE,
                listOf("وَ", "فَ", "مِنْ", "ثُمَّ"), 2, "مِنْ adalah Huruf Jar, bukan Huruf Athaf."),
            QuizQuestion("m9q3", "m9", "Pernyataan: Huruf athaf 'ثُمَّ' bermakna urutan langsung tanpa jeda waktu.", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 1, "Salah. Urutan langsung tanpa jeda memakai فَـ, sedangkan ثُمَّ menunjukkan urutan dengan jeda waktu."),
            QuizQuestion("m9q4", "m9", "Dalam kalimat 'جَاءَ زَيْدٌ وَعَمْرٌو', apa kedudukan 'عَمْرٌو'?", "جَاءَ زَيْدٌ وَعَمْرٌو", QuizType.GUESS_IRAB,
                listOf("Fa'il pertama", "Ma'thuf, marfu' mengikuti زَيْدٌ", "Maf'ul Bih", "Badal"),
                1, "عَمْرٌو terletak setelah huruf athaf وَ, sehingga menjadi Ma'thuf yang marfu' mengikuti زَيْدٌ.")
        )
    )

    private fun lessonIrabFariyah() = Lesson(
        id = "m10",
        levelId = "menengah",
        title = "Tanda I'rab Cabang (Far'iyah)",
        titleAr = "علامات الإعراب الفرعية",
        order = 10,
        summary = "Memahami tanda i'rab selain harakat asli: Al-Af'alul Khamsah, Isim Ghairu Munsharif, serta Isim Maqshur & Manqush.",
        sections = listOf(
            LessonSection(
                title = "Al-Af'alul Khamsah (الأفعال الخمسة)",
                content = "Al-Af'alul Khamsah adalah setiap fi'il mudhari' yang bersambung dengan Alif Tatsniyah (انِ), Wawu Jama'ah (ونَ), atau Ya' Mukhathabah (ينَ):\n\n• يَفْعَلَانِ / تَفْعَلَانِ\n• يَفْعَلُونَ / تَفْعَلُونَ\n• تَفْعَلِينَ\n\nTanda I'rabnya:\n• Rafa' = Tetapnya Nun (ثبوت النون): يَكْتُبُونَ\n• Nashab & Jazm = Hapusnya Nun (حذف النون): لَنْ يَكْتُبُوا / لَمْ يَكْتُبُوا",
                arabicText = "تُرْفَعُ بِثُبُوتِ النُّونِ وَتُنْصَبُ وَتُجْزَمُ بِحَذْفِهَا",
                highlight = "Al-Af'alul Khamsah: Rafa' pakai Nun, Nashab/Jazm buang Nun"
            ),
            LessonSection(
                title = "Isim Ghairu Munsharif (الممنوع من الصرف)",
                content = "Isim Ghairu Munsharif adalah isim yang tidak menerima tanwin dan tanda jar-nya memakai FATHAH (bukan kasrah).\n\nContoh kelompoknya:\n• Nama perempuan atau berakhir ة: عَائِشَةُ، مَكَّةُ، حَمْزَةُ\n• Nama non-Arab: إِبْرَاهِيمُ، يُوسُفُ\n• Mengikuti wazan أَفْعَلُ: أَحْمَدُ، أَكْبَرُ\n• Shighah Muntahal Jumu': مَسَاجِدُ، مَدَارِسُ\n\nContoh Jar: سَلَّمْتُ عَلَى أَحْمَدَ (pakai fathah, bukan أَحْمَدٍ). Kecuali jika ber-ال atau mudhaf, maka kembali pakai kasrah: فِي المَسَاجِدِ.",
                highlight = "Isim Ghairu Munsharif: tanpa tanwin & majrur dengan fathah"
            ),
            LessonSection(
                title = "Isim Maqshur & Manqush (I'rab Taqdiri)",
                content = "1. Isim Maqshur: berakhir Alif lazimah (ى / ا), contoh: الفَتَى، مُوسَى.\n   Semua harakat i'rabnya (dhammah, fathah, kasrah) diperkirakan (muqaddarah).\n\n2. Isim Manqush: berakhir Ya' lazimah (ي) sebelumnya kasrah, contoh: القَاضِي.\n   Rafa' & Jar muqaddarah, sedangkan Nashab tampak jelas dengan fathah: رَأَيْتُ القَاضِيَ."
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "صَلَّيْتُ فِي مَسَاجِدَ كَثِيرَةٍ",
                transliteration = "Shallaitu fii masaajida katsiiratin",
                translation = "Saya shalat di banyak masjid",
                analysis = "مَسَاجِدَ adalah Isim Ghairu Munsharif (Shighah Muntahal Jumu'). Karena didahului huruf jar فِي, ia majrur dengan fathah pengganti kasrah.",
                wordByWord = listOf(
                    WordAnalysis("صَلَّيْتُ", "saya shalat", "Fi'il + Fa'il", ""),
                    WordAnalysis("فِي", "di", "Huruf Jar", ""),
                    WordAnalysis("مَسَاجِدَ", "masjid-masjid", "Isim Majrur (Ghairu Munsharif)", "majrur bi fathah"),
                    WordAnalysis("كَثِيرَةٍ", "yang banyak", "Na'at", "majrur bi kasrah")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("m10q1", "m10", "Apa tanda nashab dan jazm pada Al-Af'alul Khamsah seperti 'يَذْهَبُونَ'?", "", QuizType.MULTIPLE_CHOICE,
                listOf("Fathah dan Sukun", "Hapusnya huruf Nun (حذف النون)", "Kasrah", "Wawu"),
                1, "Al-Af'alul Khamsah marfu' dengan tetapnya Nun, dan manshub/majzum dengan menghapus Nun (contoh: لَنْ يَذْهَبُوا)."),
            QuizQuestion("m10q2", "m10", "Manakah penulisan yang benar untuk kalimat 'Saya pergi ke rumah Ibrahim'?", "", QuizType.MULTIPLE_CHOICE,
                listOf("ذَهَبْتُ إِلَى بَيْتِ إِبْرَاهِيمٍ", "ذَهَبْتُ إِلَى بَيْتِ إِبْرَاهِيمَ", "ذَهَبْتُ إِلَى بَيْتِ إِبْرَاهِيمُ", "ذَهَبْتُ إِلَى بَيْتُ إِبْرَاهِيمَ"),
                1, "إِبْرَاهِيمَ adalah Isim Ghairu Munsharif (nama non-Arab), sehingga saat menjadi mudhaf ilaih (majrur) tandanya adalah fathah."),
            QuizQuestion("m10q3", "m10", "Pernyataan: Isim Ghairu Munsharif boleh diberi tanwin pada kondisi normal.", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 1, "Salah. Arti Ghairu Munsharif adalah 'tidak menerima tanwin'."),
            QuizQuestion("m10q4", "m10", "Dalam kalimat 'رَأَيْتُ القَاضِيَ', apakah harakat akhir 'القَاضِيَ' tampak jelas atau diperkirakan?", "رَأَيْتُ القَاضِيَ", QuizType.GUESS_IRAB,
                listOf("Tampak jelas dengan fathah (Zahir)", "Diperkirakan (Muqaddar)", "Majrur", "Majzum"),
                0, "Pada Isim Manqush (seperti القَاضِي), tanda nashab berupa fathah tetap tampak jelas (zahir).")
        )
    )

    private fun lessonNaibulFail() = Lesson(
        id = "m11",
        levelId = "menengah",
        title = "Na'ibul Fa'il (Pengganti Subjek)",
        titleAr = "نائب الفاعل",
        order = 11,
        summary = "Kalimat pasif dalam bahasa Arab: cara membentuk Fi'il Majhul dan kedudukan Na'ibul Fa'il yang marfu'.",
        sections = listOf(
            LessonSection(
                title = "Pengertian Na'ibul Fa'il",
                content = "Na'ibul Fa'il adalah isim marfu' yang menggantikan posisi Fa'il (pelaku) setelah Fa'il tersebut dihapus, sehingga kalimat menjadi kalimat pasif (di-/ter-).\n\nBandingkan:\n• Aktif (Ma'lum): كَتَبَ الطَّالِبُ الدَّرْسَ (Murid menulis pelajaran)\n• Pasif (Majhul): كُتِبَ الدَّرْسُ (Pelajaran telah ditulis)\n\nPerubahan yang terjadi:\n1. Fi'il diubah ke bentuk Majhul.\n2. Fa'il (الطَّالِبُ) dibuang.\n3. Maf'ul Bih (الدَّرْسَ) naik menggantikan Fa'il menjadi Na'ibul Fa'il dan berubah menjadi MARFU' (الدَّرْسُ).",
                arabicText = "نَائِبُ الفَاعِلِ: اسْمٌ مَرْفُوعٌ حَلَّ مَحَلَّ الفَاعِلِ بَعْدَ حَذْفِهِ",
                highlight = "Na'ibul Fa'il hukumnya selalu MARFU', seperti Fa'il"
            ),
            LessonSection(
                title = "Rumus Membuat Fi'il Majhul (Pasif)",
                content = "1. Fi'il Madhi Majhul: Dhammah huruf pertama, kasrah huruf sebelum terakhir.\n   كَتَبَ ← كُتِبَ (ditulis) | فَتَحَ ← فُتِحَ (dibuka)\n\n2. Fi'il Mudhari' Majhul: Dhammah huruf pertama, fathah huruf sebelum terakhir.\n   يَكْتُبُ ← يُكْتَبُ (sedang ditulis) | يَفْتَحُ ← يُفْتَحُ (sedang dibuka)",
                arabicText = "فَعَلَ ← فُعِلَ | يَفْعَلُ ← يُفْعَلُ",
                highlight = "Madhi Majhul: dhammah awal + kasrah sebelum akhir. Mudhari' Majhul: dhammah awal + fathah sebelum akhir"
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "فُتِحَ البَابُ",
                transliteration = "Futiha al-baabu",
                translation = "Pintu itu telah dibuka",
                analysis = "فُتِحَ adalah Fi'il Madhi Majhul (bentuk pasif dari فَتَحَ). البَابُ adalah Na'ibul Fa'il, marfu' dengan dhammah.",
                wordByWord = listOf(
                    WordAnalysis("فُتِحَ", "telah dibuka", "Fi'il Madhi Majhul", "mabni 'alal fath"),
                    WordAnalysis("البَابُ", "pintu", "Na'ibul Fa'il", "marfu' bi dhammah")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("m11q1", "m11", "Bentuk Fi'il Majhul (pasif) dari 'شَرِبَ' (meminum) adalah:", "", QuizType.MULTIPLE_CHOICE,
                listOf("شَرَبَ", "شُرِبَ", "يُشْرَبُ", "اِشْرَبْ"), 1, "Fi'il Madhi Majhul dibentuk dengan mendhammahkan huruf pertama dan mengkasrahkan huruf sebelum akhir: شُرِبَ."),
            QuizQuestion("m11q2", "m11", "Pada kalimat 'يُقْرَأُ القُرْآنُ', kedudukan 'القُرْآنُ' adalah:", "", QuizType.MULTIPLE_CHOICE,
                listOf("Maf'ul Bih", "Fa'il", "Na'ibul Fa'il", "Mubtada"), 2, "Karena يُقْرَأُ adalah Fi'il Mudhari' Majhul (dibaca), maka القُرْآنُ berkedudukan sebagai Na'ibul Fa'il (marfu')."),
            QuizQuestion("m11q3", "m11", "Pernyataan: Na'ibul Fa'il selalu ber-i'rab Marfu', sama seperti Fa'il.", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 0, "Benar! Na'ibul Fa'il menggantikan posisi Fa'il setelah kalimat dijadikan pasif, sehingga hukumnya Marfu'."),
            QuizQuestion("m11q4", "m11", "Susun kalimat pasif: 'Pintu itu telah dibuka'", "", QuizType.ARRANGE_SENTENCE,
                listOf("فُتِحَ", "البَابُ"), 0, "فُتِحَ (Fi'il Madhi Majhul) + البَابُ (Na'ibul Fa'il marfu').",
                acceptedOrders = listOf(listOf(1, 0)))
        )
    )

    private fun lessonHurufJarMajrurat() = Lesson(
        id = "m12",
        levelId = "menengah",
        title = "Huruf Jar dan Majrurat",
        titleAr = "حروف الجر والمجرورات",
        order = 12,
        summary = "Mengenal huruf-huruf jar beserta maknanya dan kapan suatu isim dihukumi Majrur.",
        sections = listOf(
            LessonSection(
                title = "Makna Huruf Jar Utama",
                content = "Setiap isim yang didahului oleh Huruf Jar wajib ber-i'rab MAJRUR.\n\nHuruf Jar yang paling sering digunakan:\n• مِنْ (dari / sebagian)\n• إِلَى (ke / menuju)\n• عَنْ (dari / tentang)\n• عَلَى (di atas / atas)\n• فِي (di dalam / pada)\n• بِـ (dengan / di)\n• لِـ (untuk / milik)\n• كَـ (seperti)\n• حَتَّى (hingga / sampai)\n• وَ / تَـ / بِـ (untuk sumpah / qasam, seperti وَاللَّهِ)",
                arabicText = "مِنْ - إِلَى - عَنْ - عَلَى - فِي - رُبَّ - البَاءُ - الكَافُ - اللَّامُ",
                highlight = "Isim setelah Huruf Jar selalu MAJRUR"
            ),
            LessonSection(
                title = "3 Sebab Isim Menjadi Majrur (المجرورات)",
                content = "Dalam Ilmu Nahwu, isim hanya bisa menjadi Majrur karena 3 sebab:\n\n1. Majrur bi Harfil Jar (didahului huruf jar): فِي المَسْجِدِ\n2. Majrur bil Idhafah (menjadi Mudhaf Ilaih): بَابُ المَسْجِدِ\n3. Majrur bit-Tabi'iyyah (mengikuti isim majrur sebagai Na'at/Badal/Taukid/Ma'thuf): فِي المَسْجِدِ الكَبِيرِ",
                highlight = "Hafalkan 3 sebab Majrur: Huruf Jar, Idhafah, dan Tawabi'"
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "كَتَبْتُ الرِّسَالَةَ بِالقَلَمِ الأَسْوَدِ",
                transliteration = "Katabtu ar-risaalata bil qalami al-aswadi",
                translation = "Saya menulis surat itu dengan pena hitam",
                analysis = "القَلَمِ majrur karena huruf jar بِ. الأَسْوَدِ majrur karena menjadi Na'at dari القَلَمِ.",
                wordByWord = listOf(
                    WordAnalysis("كَتَبْتُ", "saya menulis", "Fi'il + Fa'il", ""),
                    WordAnalysis("الرِّسَالَةَ", "surat", "Maf'ul Bih", "manshub bi fathah"),
                    WordAnalysis("بِـ", "dengan", "Huruf Jar", ""),
                    WordAnalysis("القَلَمِ", "pena", "Isim Majrur", "majrur bi kasrah"),
                    WordAnalysis("الأَسْوَدِ", "hitam", "Na'at", "majrur bi kasrah")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("m12q1", "m12", "Manakah harakat yang tepat untuk 'الكتابُ' setelah huruf jar 'عَلَى'?", "", QuizType.MULTIPLE_CHOICE,
                listOf("عَلَى الكِتَابُ", "عَلَى الكِتَابَ", "عَلَى الكِتَابِ", "عَلَى الكِتَابْ"), 2, "Huruf jar عَلَى memajrurkan isim sesudahnya, dan tanda jar isim mufrad adalah kasrah: الكِتَابِ."),
            QuizQuestion("m12q2", "m12", "Pada frasa 'نُورُ الشَّمْسِ' (cahaya matahari), mengapa 'الشَّمْسِ' berharakat kasrah?", "", QuizType.MULTIPLE_CHOICE,
                listOf("Karena didahului Huruf Jar", "Karena menjadi Mudhaf Ilaih", "Karena menjadi Fa'il", "Karena menjadi Maf'ul Bih"),
                1, "الشَّمْسِ menjadi majrur karena posisinya sebagai Mudhaf Ilaih (disandarkan pada نُورُ)."),
            QuizQuestion("m12q3", "m12", "Pernyataan: Fi'il bisa didahului oleh Huruf Jar secara langsung.", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 1, "Salah. Huruf Jar adalah tanda khusus Isim dan hanya masuk pada Isim."),
            QuizQuestion("m12q4", "m12", "Susun kalimat: 'Murid itu pergi ke sekolah'", "", QuizType.ARRANGE_SENTENCE,
                listOf("ذَهَبَ", "الطَّالِبُ", "إِلَى", "المَدْرَسَةِ"), 0, "ذَهَبَ (Fi'il) + الطَّالِبُ (Fa'il) + إِلَى المَدْرَسَةِ (Jar wa Majrur).",
                acceptedOrders = listOf(listOf(1, 0, 2, 3), listOf(0, 2, 3, 1), listOf(2, 3, 0, 1)))
        )
    )

    private fun lessonNawashibJawazim() = Lesson(
        id = "m13",
        levelId = "menengah",
        title = "Amil Nawashib & Jawazim",
        titleAr = "نواصب وجوازم المضارع",
        order = 13,
        summary = "Huruf-huruf yang mengubah i'rab Fi'il Mudhari' menjadi Manshub (Nawashib) atau Majzum (Jawazim).",
        sections = listOf(
            LessonSection(
                title = "Amil Nawashib (Penashab Fi'il Mudhari')",
                content = "Fi'il Mudhari' hukum asalnya MARFU' (يَكْتُبُ). Ia berubah menjadi MANSHUB jika didahului Amil Nawashib:\n\n• أَنْ (bahwa / untuk): أُرِيدُ أَنْ أَتَعَلَّمَ\n• لَنْ (tidak akan): لَنْ أَكْذِبَ\n• كَيْ / لِكَيْ (supaya/agar): أَدْرُسُ كَيْ أَنْجَحَ\n• حَتَّى (hingga): اِصْبِرْ حَتَّى تَفُوزَ\n• لَامُ التَّعْلِيلِ (لِـ = agar): جِئْتُ لِأَتَعَلَّمَ",
                arabicText = "أَنْ - لَنْ - كَيْ - إِذَنْ - حَتَّى - لَامُ التَّعْلِيلِ",
                highlight = "Nawashib membuat Fi'il Mudhari' berakhiran fathah (atau membuang nun)"
            ),
            LessonSection(
                title = "Amil Jawazim (Penjazm Fi'il Mudhari')",
                content = "Fi'il Mudhari' menjadi MAJZUM jika didahului Amil Jawazim:\n\n1. Menjazmkan 1 Fi'il:\n   • لَمْ (tidak/belum): لَمْ يَذْهَبْ\n   • لَمَّا (belum): لَمَّا يَرْجِعْ\n   • لَامُ الأَمْرِ (لِـ = hendaklah): لِيَقُلْ خَيْرًا\n   • لَا النَّاهِيَةُ (jangan): لَا تَحْزَنْ\n\n2. Menjazmkan 2 Fi'il (Alat Syarat — Fi'il Syarat & Jawab Syarat):\n   • إِنْ (jika), مَنْ (barangsiapa), مَا (apa saja)\n   Contoh: مَنْ يَجْتَهِدْ يَنْجَحْ (Barangsiapa bersungguh-sungguh, ia akan berhasil).",
                arabicText = "لَمْ - لَمَّا - لَامُ الأَمْرِ - لَا النَّاهِيَةُ | إِنْ - مَنْ",
                highlight = "Jawazim membuat Fi'il Mudhari' berakhiran sukun (atau membuang nun/huruf illat)"
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "لَنْ يَنْجَحَ الكَسْلَانُ وَلَمْ يَحْضُرْ",
                transliteration = "Lan yanjaha al-kaslaanu wa lam yahdhur",
                translation = "Pemalas tidak akan sukses dan dia belum hadir",
                analysis = "لَنْ menashabkan يَنْجَحَ (fathah). لَمْ menjazmkan يَحْضُرْ (sukun).",
                wordByWord = listOf(
                    WordAnalysis("لَنْ", "tidak akan", "Huruf Nashab", ""),
                    WordAnalysis("يَنْجَحَ", "sukses", "Fi'il Mudhari' Manshub", "manshub bi fathah"),
                    WordAnalysis("الكَسْلَانُ", "pemalas", "Fa'il", "marfu' bi dhammah"),
                    WordAnalysis("وَ", "dan", "Huruf Athaf", ""),
                    WordAnalysis("لَمْ", "belum/tidak", "Huruf Jazm", ""),
                    WordAnalysis("يَحْضُرْ", "hadir", "Fi'il Mudhari' Majzum", "majzum bi sukun")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("m13q1", "m13", "Manakah harakat akhir 'يَخْرُجَ/يَخْرُجْ' yang benar setelah 'لَمْ'?", "", QuizType.MULTIPLE_CHOICE,
                listOf("لَمْ يَخْرُجُ", "لَمْ يَخْرُجَ", "لَمْ يَخْرُجْ", "لَمْ يَخْرُجِ"), 2, "لَمْ adalah huruf jazm, sehingga Fi'il Mudhari' sesudahnya majzum dengan tanda sukun: لَمْ يَخْرُجْ."),
            QuizQuestion("m13q2", "m13", "Pada kalimat 'أُحِبُّ أَنْ أَقْرَأَ القُرْآنَ', mengapa 'أَقْرَأَ' berharakat fathah?", "", QuizType.MULTIPLE_CHOICE,
                listOf("Karena Fi'il Madhi", "Karena didahului huruf nashab أَنْ", "Karena menjadi Maf'ul Bih", "Karena didahului huruf jar"),
                1, "أَنْ adalah salah satu huruf Nawashib yang menashabkan Fi'il Mudhari' sesudahnya."),
            QuizQuestion("m13q3", "m13", "Pernyataan: 'لَا' pada kalimat 'لَا تَحْزَنْ' (Jangan bersedih!) adalah Laa Nahiyah yang menjazmkan Fi'il Mudhari'.", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 0, "Benar! Laa Nahiyah (larangan) termasuk Amil Jawazim yang menjazmkan Fi'il Mudhari'."),
            QuizQuestion("m13q4", "m13", "Susun kalimat: 'Saya tidak akan berdusta'", "", QuizType.ARRANGE_SENTENCE,
                listOf("لَنْ", "أَكْذِبَ"), 0, "لَنْ (Huruf Nashab) + أَكْذِبَ (Fi'il Mudhari' Manshub bi fathah).")
        )
    )

    // ==================== LEVEL LANJUTAN ====================
    private fun levelLanjutan(): Level = Level(
        id = "lanjutan",
        type = LevelType.LANJUTAN,
        title = "Lanjutan",
        titleAr = "المتقدم",
        description = "Kaidah lanjutan: Kana wa Akhwatuha, Inna wa Akhwatuha, dan topik lanjut lainnya.",
        icon = "🏆",
        lessons = listOf(
            lessonKana(),
            lessonInna(),
            lessonIsimMaushul(),
            lessonIsimIsyarah(),
            lessonAsmaulKhomsah(),
            lessonJumlahFiliyahKompleks(),
            lessonTamyiz(),
            lessonHal(),
            lessonMustatsna(),
            lessonMafulMuthlaqLiajlih(),
            lessonZharaf(),
            lessonMunada(),
            lessonAdadMadud(),
            lessonLaaNafiyahLilJinsi(),
            lessonKaadaWaAkhwatuha(),
            lessonMafulMaah(),
            lessonIsimFiil()
        ),
        requiredLevel = "menengah"
    )

    private fun lessonKana() = Lesson(
        id = "l1",
        levelId = "lanjutan",
        title = "Kana wa Akhwatuha",
        titleAr = "كان وأخواتها",
        order = 1,
        summary = "Fi'il naqish yang me-rafa'-kan Isim-nya dan me-nashab-kan Khabar-nya.",
        sections = listOf(
            LessonSection(
                title = "Kana dan Saudara-saudaranya",
                content = "Kana wa Akhwatuha (كان وأخواتها) adalah fi'il-fi'il naqish yang masuk pada jumlah ismiyah. Hukumnya:\n• Isim Kana: tetap MARFU'\n• Khabar Kana: berubah menjadi MANSHUB\n\nDaftar utama: كَانَ (adalah/dulu), أَصْبَحَ (pagi), أَمْسَى (sore), أَضْحَى (dhuha), ظَلَّ (terus-menerus), بَاتَ (malam), صَارَ (menjadi), لَيْسَ (bukan/tidak), مَا زَالَ / مَا بَرِحَ / مَا فَتِئَ / مَا انْفَكَّ (senantiasa), مَا دَامَ (selama).",
                arabicText = "كَانَ وَأَخَوَاتُهَا تَرْفَعُ الِاسْمَ وَتَنْصِبُ الخَبَرَ"
            ),
            LessonSection(
                title = "Perubahan Sebelum & Sesudah Kana",
                content = "• Sebelum Kana: الجَوُّ جَمِيلٌ (Mubtada marfu' + Khabar marfu')\n• Sesudah Kana: كَانَ الجَوُّ جَمِيلًا (Isim Kana marfu' + Khabar Kana manshub)\n\nKhabar Kana bisa berupa Mufrad (جَمِيلًا), Jumlah Fi'liyah (كَانَ يَكْتُبُ), atau Syibhul Jumlah (كَانَ فِي البَيْتِ).",
                highlight = "Khabar Kana yang berbentuk Mufrad wajib MANSHUB"
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "كَانَ الطَّالِبُ مُجْتَهِدًا",
                transliteration = "Kaana ath-thaalibu mujtahidan",
                translation = "Murid itu dulu rajin",
                analysis = "كان = Fi'il naqish. الطالبُ = Isim Kana (marfu'). مجتهداً = Khabar Kana (manshub).",
                wordByWord = listOf(
                    WordAnalysis("كَانَ", "dulu/adalah", "Fi'il Naqish", ""),
                    WordAnalysis("الطَّالِبُ", "murid", "Isim Kana", "marfu' bi dhammah"),
                    WordAnalysis("مُجْتَهِدًا", "rajin", "Khabar Kana", "manshub bi fathah")
                )
            ),
            LessonExample(
                arabic = "لَيْسَ الكَذِبُ مَحْمُودًا",
                transliteration = "Laysa al-kadzibu mahmudaan",
                translation = "Dusta itu tidaklah terpuji",
                analysis = "ليس = Saudara Kana (berarti 'bukan'). الكذبُ = Isim Laisa (marfu'). محموداً = Khabar Laisa (manshub)."
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("l1q1", "l1", "Kana wa Akhwatuha menjadikan Khabar...", "", QuizType.MULTIPLE_CHOICE,
                listOf("Marfu'", "Manshub", "Majrur", "Tetap"), 1, "Khabar Kana menjadi Manshub."),
            QuizQuestion("l1q2", "l1", "'صَارَ الجَوُّ بَارِدًا' — Isim Kana-nya:", "", QuizType.MULTIPLE_CHOICE,
                listOf("صار", "الجوُّ", "بارداً", "Tidak ada"), 1, "الجوُّ adalah Isim Shaara (marfu' bi dhammah)."),
            QuizQuestion("l1q3", "l1", "Manakah yang BUKAN termasuk Kana wa Akhwatuha?", "", QuizType.MULTIPLE_CHOICE,
                listOf("أصبح", "ليس", "إنَّ", "صار"), 2, "إنَّ termasuk Inna wa Akhwatuha, bukan Kana wa Akhwatuha."),
            QuizQuestion("l1q4", "l1", "Susun kalimat: 'Cuaca menjadi dingin'", "", QuizType.ARRANGE_SENTENCE,
                listOf("صَارَ", "الجَوُّ", "بَارِدًا"), 0, "صَارَ (dari saudara Kana) + Isim Shaara marfu' (الجَوُّ) + Khabar Shaara manshub (بَارِدًا).",
                acceptedOrders = listOf(listOf(1, 0, 2), listOf(0, 2, 1), listOf(2, 0, 1)))
        )
    )

    private fun lessonInna() = Lesson(
        id = "l2",
        levelId = "lanjutan",
        title = "Inna wa Akhwatuha",
        titleAr = "إنّ وأخواتها",
        order = 2,
        summary = "Huruf-huruf yang me-nashab-kan Isim dan me-rafa'-kan Khabar jumlah ismiyah.",
        sections = listOf(
            LessonSection(
                title = "Inna dan Saudara-saudaranya",
                content = "Inna wa Akhwatuha (إنّ وأخواتها) adalah huruf-huruf yang masuk pada jumlah ismiyah. Hukumnya KEBALIKAN dari Kana:\n• Isim Inna: berubah menjadi MANSHUB\n• Khabar Inna: tetap MARFU'\n\nDaftar Inna wa Akhwatuha:\n1. إِنَّ (sesungguhnya)\n2. أَنَّ (bahwasanya)\n3. كَأَنَّ (seolah-olah)\n4. لَكِنَّ (akan tetapi)\n5. لَيْتَ (semoga/andai)\n6. لَعَلَّ (mudah-mudahan)",
                arabicText = "إِنَّ وَأَخَوَاتُهَا تَنْصِبُ الاسْمَ وَتَرْفَعُ الخَبَرَ"
            ),
            LessonSection(
                title = "Perubahan Sebelum & Sesudah Inna",
                content = "• Sebelum Inna: العِلْمُ نُورٌ (Mubtada marfu' + Khabar marfu')\n• Sesudah Inna: إِنَّ العِلْمَ نُورٌ (Isim Inna manshub + Khabar Inna marfu')\n\nCatatan: Jika bersambung dengan Dhamir, dhamir itu menjadi Isim Inna: إِنَّهُ غَفُورٌ.",
                highlight = "Inna menashabkan Isim dan merafa'kan Khabar"
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "إِنَّ اللهَ غَفُورٌ رَحِيمٌ",
                transliteration = "Innallaha ghafuurun rahiimun",
                translation = "Sesungguhnya Allah Maha Pengampun lagi Maha Penyayang",
                analysis = "إنَّ = Huruf musyabbaha bil fi'il. اللهَ = Isim Inna (manshub). غفورٌ رحيمٌ = Khabar Inna (marfu').",
                wordByWord = listOf(
                    WordAnalysis("إِنَّ", "sesungguhnya", "Huruf Nasakh", ""),
                    WordAnalysis("اللهَ", "Allah", "Isim Inna", "manshub bi fathah"),
                    WordAnalysis("غَفُورٌ", "Maha Pengampun", "Khabar Inna 1", "marfu' bi dhammah"),
                    WordAnalysis("رَحِيمٌ", "Maha Penyayang", "Khabar Inna 2", "marfu' bi dhammah")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("l2q1", "l2", "Inna wa Akhwatuha menjadikan Isim...", "", QuizType.MULTIPLE_CHOICE,
                listOf("Marfu'", "Manshub", "Majrur", "Majzum"), 1, "Isim Inna menjadi Manshub."),
            QuizQuestion("l2q2", "l2", "'لَعَلَّ الفَرَجَ قَرِيبٌ' — Isim-nya:", "", QuizType.MULTIPLE_CHOICE,
                listOf("لعلّ", "الفرجَ", "قريبٌ", "Tidak ada"), 1, "الفرجَ adalah Isim La'alla (manshub)."),
            QuizQuestion("l2q3", "l2", "Pernyataan: Inna wa Akhwatuha menashabkan Isim dan merafa'kan Khabar.", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 0, "Benar! Berlawanan dengan Kana, Inna wa Akhwatuha menashabkan Isim-nya dan merafa'kan Khabar-nya."),
            QuizQuestion("l2q4", "l2", "Susun kalimat: 'Sesungguhnya ilmu itu cahaya'", "", QuizType.ARRANGE_SENTENCE,
                listOf("إِنَّ", "العِلْمَ", "نُورٌ"), 0, "إِنَّ + العِلْمَ (Isim Inna manshub) + نُورٌ (Khabar Inna marfu').")
        )
    )

    private fun lessonIsimMaushul() = Lesson(
        id = "l3",
        levelId = "lanjutan",
        title = "Isim Maushul",
        titleAr = "الاسم الموصول",
        order = 3,
        summary = "Kata penghubung (yang, whom) dalam bahasa Arab.",
        sections = listOf(
            LessonSection(
                title = "Isim Maushul Khash & 'Am",
                content = "Isim Maushul (الاسم الموصول) = kata penghubung bermakna 'yang'.\n\nIsim Maushul Khash:\n• الَّذِي — yang (tunggal lk)\n• الَّتِي — yang (tunggal pr)\n• اللَّذَانِ / اللَّتَانِ — yang (dual lk/pr)\n• الَّذِينَ — yang (jamak lk)\n• اللَّاتِي / اللَّائِي — yang (jamak pr)\n\nIsim Maushul 'Am:\n• مَنْ — yang (untuk berakal)\n• مَا — yang (untuk tidak berakal)"
            ),
            LessonSection(
                title = "Shilah Maushul & 'Aid",
                content = "Setiap Isim Maushul wajib diikuti Shilah Maushul (kalimat penjelas) yang mengandung dhamir penghubung ('Aid) yang kembali ke Isim Maushul:\n• جَاءَ الطَّالِبُ الَّذِي نَجَحَ (dhamirnya tersembunyi pada نَجَحَ)\n• قَرَأْتُ الكِتَابَ الَّذِي اشْتَرَيْتُهُ (dhamir هُ kembali ke الَّذِي)",
                highlight = "Semua Isim Maushul hukumnya Mabni (kecuali bentuk Mutsanna)"
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "جَاءَ الطَّالِبُ الَّذِي نَجَحَ",
                transliteration = "Jaa'a ath-thaalibu alladzi najaha",
                translation = "Datang murid yang telah lulus",
                analysis = "الذي = Isim Maushul (yang). نجح = Shilah Maushul (kalimat penjelas). الطالب الذي نجح = murid yang lulus.",
                wordByWord = listOf(
                    WordAnalysis("جَاءَ", "datang", "Fi'il Madhi", "mabni 'alal fath"),
                    WordAnalysis("الطَّالِبُ", "murid", "Fa'il", "marfu' bi dhammah"),
                    WordAnalysis("الَّذِي", "yang", "Isim Maushul (Na'at)", "mabni fi mahalli raf'in"),
                    WordAnalysis("نَجَحَ", "telah lulus", "Fi'il Madhi (Shilah)", "mabni 'alal fath")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("l3q1", "l3", "Isim Maushul untuk jamak mudzakkar:", "", QuizType.MULTIPLE_CHOICE,
                listOf("الذي", "التي", "الذين", "اللتان"), 2, "الذين digunakan untuk jamak mudzakkar (laki-laki banyak)."),
            QuizQuestion("l3q2", "l3", "'مَنْ' digunakan untuk...", "", QuizType.MULTIPLE_CHOICE,
                listOf("Benda mati", "Yang berakal", "Tempat", "Waktu"), 1, "مَنْ adalah Isim Maushul 'Am untuk yang berakal."),
            QuizQuestion("l3q3", "l3", "Pernyataan: Isim Maushul 'الَّتِي' digunakan untuk mufrad mu'annats (tunggal perempuan).", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 0, "Benar! الَّتِي digunakan untuk satu perempuan atau jamak benda tak berakal."),
            QuizQuestion("l3q4", "l3", "Susun kalimat: 'Datang murid yang telah lulus'", "", QuizType.ARRANGE_SENTENCE,
                listOf("جَاءَ", "الطَّالِبُ", "الَّذِي", "نَجَحَ"), 0, "جَاءَ الطَّالِبُ الَّذِي نَجَحَ (الَّذِي menghubungkan الطَّالِبُ dengan shilah-nya نَجَحَ).",
                acceptedOrders = listOf(listOf(1, 2, 3, 0)))
        )
    )

    private fun lessonIsimIsyarah() = Lesson(
        id = "l4",
        levelId = "lanjutan",
        title = "Isim Isyarah",
        titleAr = "اسم الإشارة",
        order = 4,
        summary = "Kata tunjuk (ini, itu) dalam bahasa Arab.",
        sections = listOf(
            LessonSection(
                title = "Isim Isyarah Dekat & Jauh",
                content = "Isim Isyarah (اسم الإشارة) = kata tunjuk (ini/itu).\n\nDekat (قريب):\n• هَذَا — ini (mudzakkar mufrad)\n• هَذِهِ — ini (muannats mufrad)\n• هَذَانِ / هَاتَانِ — ini (mutsanna lk/pr)\n• هَؤُلَاءِ — ini (jamak)\n\nJauh (بعيد):\n• ذَلِكَ — itu (mudzakkar mufrad)\n• تِلْكَ — itu (muannats mufrad)\n• أُولَئِكَ — itu (jamak)"
            ),
            LessonSection(
                title = "Isim Isyarah + Kata Ber-ال",
                content = "Isim Isyarah hukumnya MABNI (harakat akhirnya tetap). Perhatikan perbedaan:\n• هَذَا كِتَابٌ (Ini adalah buku → كِتَابٌ sebagai Khabar)\n• هَذَا الكِتَابُ مُفِيدٌ (Buku ini bermanfaat → الكِتَابُ ber-ال menjadi Badal, مُفِيدٌ sebagai Khabar)",
                highlight = "Isim ber-ال setelah Isim Isyarah umumnya menjadi Badal"
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "هَذَا كِتَابٌ مُفِيدٌ",
                transliteration = "Haadza kitaabun mufiidun",
                translation = "Ini buku yang bermanfaat",
                analysis = "هذا = Isim Isyarah (Mubtada, mabni). كتاب = Khabar (marfu'). مفيد = Na'at dari كتاب.",
                wordByWord = listOf(
                    WordAnalysis("هَذَا", "ini", "Isim Isyarah/Mubtada", "mabni"),
                    WordAnalysis("كِتَابٌ", "buku", "Khabar", "marfu'"),
                    WordAnalysis("مُفِيدٌ", "bermanfaat", "Na'at", "marfu'")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("l4q1", "l4", "'تِلْكَ' digunakan untuk:", "", QuizType.MULTIPLE_CHOICE,
                listOf("Dekat mudzakkar", "Jauh muannats mufrad", "Jamak", "Mutsanna"), 1, "تلكَ untuk menunjuk jauh, muannats mufrad (itu — perempuan)."),
            QuizQuestion("l4q2", "l4", "Isim Isyarah hukumnya...", "", QuizType.MULTIPLE_CHOICE,
                listOf("Mu'rab", "Mabni", "Selalu marfu'", "Selalu manshub"), 1, "Isim Isyarah adalah Mabni (harakat akhirnya tetap/tidak berubah)."),
            QuizQuestion("l4q3", "l4", "Pernyataan: Kata tunjuk 'هَؤُلَاءِ' dan 'أُولَئِكَ' digunakan untuk bentuk Jamak.", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 0, "Benar! هَؤُلَاءِ (ini - jamak dekat) dan أُولَئِكَ (itu - jamak jauh)."),
            QuizQuestion("l4q4", "l4", "Susun kalimat: 'Ini adalah buku yang bermanfaat'", "", QuizType.ARRANGE_SENTENCE,
                listOf("هَذَا", "كِتَابٌ", "مُفِيدٌ"), 0, "هَذَا (Mubtada) + كِتَابٌ (Khabar) + مُفِيدٌ (Na'at).")
        )
    )

    private fun lessonAsmaulKhomsah() = Lesson(
        id = "l5",
        levelId = "lanjutan",
        title = "Asma'ul Khomsah",
        titleAr = "الأسماء الخمسة",
        order = 5,
        summary = "Lima isim istimewa yang i'rab-nya dengan huruf (bukan harakat biasa).",
        sections = listOf(
            LessonSection(
                title = "5 Isim Istimewa & Tanda I'rabnya",
                content = "Asma'ul Khomsah (الأسماء الخمسة) = 5 isim yang i'rabnya menggunakan huruf:\n1. أَبٌ (ayah) → أَبُو / أَبَا / أَبِي\n2. أَخٌ (saudara) → أَخُو / أَخَا / أَخِي\n3. حَمٌ (mertua) → حَمُو / حَمَا / حَمِي\n4. فُو (mulut) → فُو / فَا / فِي\n5. ذُو (pemilik) → ذُو / ذَا / ذِي\n\nTanda i'rabnya:\n• Rafa': WAW (و) → جَاءَ أَبُوكَ\n• Nashab: ALIF (ا) → رَأَيْتُ أَبَاكَ\n• Jar: YA' (ي) → مَرَرْتُ بِأَبِيكَ"
            ),
            LessonSection(
                title = "Syarat I'rab dengan Huruf",
                content = "Asma'ul Khomsah hanya di-i'rab dengan huruf (و/ا/ي) jika memenuhi syarat:\n1. Berbentuk Mufrad (tunggal)\n2. Tidak di-tashghir\n3. Mudhaf kepada selain Ya' Mutakallim (jika mudhaf ke ي seperti أَبِي = ayahku, i'rabnya muqaddar).",
                highlight = "Jika tidak mudhaf (أَبٌ) atau mudhaf ke ي (أَبِي), i'rabnya tidak memakai و/ا/ي"
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "جَاءَ أَبُوكَ ← رَأَيْتُ أَبَاكَ ← سَلَّمْتُ عَلَى أَبِيكَ",
                transliteration = "Jaa'a abuuka / Ra'aytu abaaka / Sallamtu 'ala abiika",
                translation = "Ayahmu datang / Aku melihat ayahmu / Aku memberi salam pada ayahmu",
                analysis = "أبو (rafa' dengan waw) → أبا (nashab dengan alif) → أبي (jar dengan ya'). Perubahan terjadi pada huruf, bukan harakat!",
                wordByWord = listOf(
                    WordAnalysis("أَبُوكَ", "ayahmu (subjek)", "Fa'il + Mudhaf Ilaih", "marfu' bi wawu"),
                    WordAnalysis("أَبَاكَ", "ayahmu (objek)", "Maf'ul Bih + Mudhaf Ilaih", "manshub bi alif"),
                    WordAnalysis("أَبِيكَ", "ayahmu (jar)", "Isim Majrur + Mudhaf Ilaih", "majrur bi ya'")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("l5q1", "l5", "Tanda rafa' Asma'ul Khomsah:", "", QuizType.MULTIPLE_CHOICE,
                listOf("Dhammah", "Waw", "Alif", "Ya'"), 1, "Asma'ul Khomsah di-rafa'-kan dengan Waw."),
            QuizQuestion("l5q2", "l5", "Manakah yang BUKAN Asma'ul Khomsah?", "", QuizType.MULTIPLE_CHOICE,
                listOf("أب", "أخ", "اسم", "ذو"), 2, "اسم bukan termasuk Asma'ul Khomsah."),
            QuizQuestion("l5q3", "l5", "Pernyataan: Tanda nashab Asma'ul Khomsah adalah huruf Alif (ا), seperti رَأَيْتُ أَخَاكَ.", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 0, "Benar! Rafa' dengan Wawu (أَخُوكَ), Nashab dengan Alif (أَخَاكَ), dan Jar dengan Ya' (أَخِيكَ)."),
            QuizQuestion("l5q4", "l5", "Dalam kalimat 'ذُو العِلْمِ مُحْتَرَمٌ', tanda rafa' kata 'ذُو' adalah:", "ذُو العِلْمِ مُحْتَرَمٌ", QuizType.GUESS_IRAB,
                listOf("Dhammah", "Huruf Wawu (و)", "Huruf Alif", "Huruf Ya'"),
                1, "ذُو adalah salah satu Asma'ul Khomsah pada posisi Mubtada (marfu'), sehingga tanda rafa'-nya adalah Wawu.")
        )
    )

    private fun lessonJumlahFiliyahKompleks() = Lesson(
        id = "l6",
        levelId = "lanjutan",
        title = "Jumlah Fi'liyah Kompleks",
        titleAr = "الجملة الفعلية المركبة",
        order = 6,
        summary = "Analisa kalimat verbal yang kompleks dengan berbagai unsur pelengkap.",
        sections = listOf(
            LessonSection(
                title = "Struktur Dasar & Unsur Pelengkap",
                content = "Jumlah Fi'liyah dasar adalah Fi'il + Fa'il (+ Maf'ul Bih). Namun dalam kalimat kompleks, dapat ditambahkan pelengkap (Fadhlah):\n\n• Maf'ul Muthlaq: penegas/penjelas fi'il → ضَرَبْتُهُ ضَرْبًا شَدِيدًا\n• Maf'ul Li-ajlih: alasan/tujuan → قُمْتُ إِجْلَالًا لِلْمُعَلِّمِ"
            ),
            LessonSection(
                title = "Keterangan Waktu, Tempat, & Penyertaan",
                content = "• Maf'ul Fih (Zharaf): keterangan waktu/tempat → صُمْتُ يَوْمَ الاثْنَيْنِ\n• Maf'ul Ma'ah: kebersamaan setelah Wawu Ma'iyyah → مَشَيْتُ وَالنَّهْرَ\n• Jar wa Majrur: keterangan tambahan → فِي المَكْتَبَةِ\n\nSemua Maf'ul (kecuali Jar Majrur) ber-i'rab MANSHUB.",
                highlight = "Kelima Maf'ul semuanya ber-i'rab Manshub"
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "دَرَسَ الطَّالِبُ الدَّرْسَ دِرَاسَةً جَيِّدَةً فِي المَكْتَبَةِ يَوْمَ السَّبْتِ",
                transliteration = "Darasa ath-thaalibu ad-darsa diraasatan jayyidatan fil maktabati yawma as-sabti",
                translation = "Murid mempelajari pelajaran itu dengan baik di perpustakaan pada hari Sabtu",
                analysis = "درس = Fi'il. الطالبُ = Fa'il. الدرسَ = Maf'ul Bih. دراسةً جيدةً = Maf'ul Muthlaq. في المكتبة = Jar Majrur. يومَ السبتِ = Dharaf zaman.",
                wordByWord = listOf(
                    WordAnalysis("دَرَسَ", "mempelajari", "Fi'il Madhi", ""),
                    WordAnalysis("الطَّالِبُ", "murid", "Fa'il", "marfu' bi dhammah"),
                    WordAnalysis("الدَّرْسَ", "pelajaran", "Maf'ul Bih", "manshub bi fathah"),
                    WordAnalysis("دِرَاسَةً", "pembelajaran", "Maf'ul Muthlaq", "manshub bi fathah"),
                    WordAnalysis("جَيِّدَةً", "yang baik", "Na'at", "manshub bi fathah"),
                    WordAnalysis("فِي المَكْتَبَةِ", "di perpustakaan", "Jar wa Majrur", "majrur bi kasrah"),
                    WordAnalysis("يَوْمَ السَّبْتِ", "pada hari Sabtu", "Zharaf Zaman + Mudhaf Ilaih", "manshub bi fathah")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("l6q1", "l6", "Maf'ul Muthlaq berfungsi untuk...", "", QuizType.MULTIPLE_CHOICE,
                listOf("Menunjukkan tempat", "Menguatkan makna fi'il", "Menunjukkan alasan", "Menunjukkan kebersamaan"),
                1, "Maf'ul Muthlaq berfungsi menguatkan atau menjelaskan makna fi'il."),
            QuizQuestion("l6q2", "l6", "Semua jenis Maf'ul (Maf'ul Bih, Muthlaq, Li-ajlih, Fih, Ma'ah) ber-i'rab Manshub.", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 0, "Benar! Kelima Maf'ul dalam bahasa Arab termasuk kelompok Manshubat."),
            QuizQuestion("l6q3", "l6", "Pada kalimat 'قُمْتُ إِجْلَالًا لِلْمُعَلِّمِ', kata 'إِجْلَالًا' adalah:", "قُمْتُ إِجْلَالًا لِلْمُعَلِّمِ", QuizType.GUESS_IRAB,
                listOf("Maf'ul Bih", "Maf'ul Li-ajlih", "Maf'ul Muthlaq", "Fa'il"),
                1, "إِجْلَالًا menjelaskan alasan berdiri (karena menghormati), sehingga menjadi Maf'ul Li-ajlih."),
            QuizQuestion("l6q4", "l6", "Susun kalimat: 'Murid itu mempelajari pelajaran di perpustakaan'", "", QuizType.ARRANGE_SENTENCE,
                listOf("دَرَسَ", "الطَّالِبُ", "الدَّرْسَ", "فِي المَكْتَبَةِ"), 0, "دَرَسَ (Fi'il) + الطَّالِبُ (Fa'il) + الدَّرْسَ (Maf'ul Bih) + فِي المَكْتَبَةِ (Jar Majrur).",
                acceptedOrders = listOf(listOf(1, 0, 2, 3), listOf(0, 2, 1, 3), listOf(0, 1, 3, 2), listOf(0, 3, 1, 2), listOf(0, 2, 3, 1), listOf(3, 0, 1, 2), listOf(2, 0, 1, 3), listOf(1, 0, 3, 2)))
        )
    )

    private fun lessonTamyiz() = Lesson(
        id = "l7",
        levelId = "lanjutan",
        title = "Tamyiz",
        titleAr = "التمييز",
        order = 7,
        summary = "Isim nakirah manshub yang menjelaskan kesamaran suatu kata/kalimat.",
        sections = listOf(
            LessonSection(
                title = "Pengertian Tamyiz",
                content = "Tamyiz (التمييز) adalah isim nakirah manshub yang menghilangkan kesamaran kata atau kalimat sebelumnya.\n\nTamyiz selalu NAKIRAH dan MANSHUB.",
                arabicText = "التَّمْيِيزُ: اسْمٌ نَكِرَةٌ مَنْصُوبٌ يُزِيلُ إِبْهَامَ مَا قَبْلَهُ"
            ),
            LessonSection(
                title = "2 Jenis Tamyiz",
                content = "1. Tamyiz Mufrad (Malfuzh): menjelaskan kesamaran satu kata (takaran, timbangan, ukuran, bilangan).\n   عِنْدِي عِشْرُونَ كِتَابًا (Aku punya 20 buku) — كِتَابًا = tamyiz\n\n2. Tamyiz Jumlah (Malhuzh/Nisbah): menjelaskan kesamaran satu kalimat.\n   طَابَ مُحَمَّدٌ نَفْسًا (Muhammad baik jiwanya) — نَفْسًا = tamyiz",
                highlight = "Tamyiz Mufrad menjelaskan kata (bilangan/takaran); Tamyiz Jumlah menjelaskan kalimat"
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "اشْتَرَيْتُ رِطْلًا زَيْتًا",
                transliteration = "Isytaraytu rithlan zaytan",
                translation = "Saya membeli satu rithl minyak",
                analysis = "زيتاً = Tamyiz, menjelaskan kesamaran رطلاً (satu rithl apa?). Nakirah dan manshub.",
                wordByWord = listOf(
                    WordAnalysis("اشْتَرَيْتُ", "saya membeli", "Fi'il Madhi + Fa'il", ""),
                    WordAnalysis("رِطْلًا", "satu rithl", "Maf'ul Bih", "manshub bi fathah"),
                    WordAnalysis("زَيْتًا", "minyak", "Tamyiz", "manshub bi fathah")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("l7q1", "l7", "Tamyiz harus berupa...", "", QuizType.MULTIPLE_CHOICE,
                listOf("Isim ma'rifah marfu'", "Isim nakirah manshub", "Fi'il", "Huruf"), 1, "Tamyiz selalu berupa isim nakirah manshub."),
            QuizQuestion("l7q2", "l7", "Susun kalimat: 'Saya memiliki dua puluh buku'", "", QuizType.ARRANGE_SENTENCE,
                listOf("عِنْدِي", "عِشْرُونَ", "كِتَابًا"), 0, "عِنْدِي (Khabar Muqaddam) + عِشْرُونَ (Mubtada Mu'akhkhar) + كِتَابًا (Tamyiz manshub).",
                acceptedOrders = listOf(listOf(1, 2, 0))),
            QuizQuestion("l7q3", "l7", "Pernyataan: Tamyiz harus berupa isim Ma'rifah yang Marfu'.", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 1, "Salah. Tamyiz harus berupa isim Nakirah dan ber-i'rab Manshub."),
            QuizQuestion("l7q4", "l7", "Dalam kalimat 'طَابَ مُحَمَّدٌ نَفْسًا', kata 'نَفْسًا' adalah:", "طَابَ مُحَمَّدٌ نَفْسًا", QuizType.GUESS_IRAB,
                listOf("Tamyiz Nisbah (Manshub)", "Fa'il (Marfu')", "Maf'ul Bih", "Badal"),
                0, "نَفْسًا menghilangkan kesamaran kalimat 'Muhammad baik (apanya? jiwanya)', sehingga menjadi Tamyiz Nisbah.")
        )
    )

    private fun lessonHal() = Lesson(
        id = "l8",
        levelId = "lanjutan",
        title = "Hal",
        titleAr = "الحال",
        order = 8,
        summary = "Isim nakirah manshub yang menjelaskan keadaan pelaku/objek saat kejadian.",
        sections = listOf(
            LessonSection(
                title = "Pengertian & Syarat Hal",
                content = "Hal (الحال) adalah isim nakirah manshub yang menjelaskan keadaan (kondisi) Shahib al-Hal saat terjadinya fi'il.\n\nContoh: جَاءَ الطَّالِبُ مُسْرِعًا\n(Murid datang dengan tergesa-gesa)\nمُسْرِعًا = Hal (manshub) — menjelaskan keadaan الطَّالِبُ saat datang.\n\nSyarat utama:\n• Shahib al-Hal (pemilik keadaan) harus MA'RIFAH.\n• Hal harus NAKIRAH dan MANSHUB.",
                arabicText = "الحَالُ: وَصْفٌ فَضْلَةٌ مَنْصُوبَةٌ مُبَيِّنَةٌ لِهَيْئَةِ صَاحِبِهَا"
            ),
            LessonSection(
                title = "4 Jenis Bentuk Hal",
                content = "1. Hal Mufrad (1 kata): جَاءَ رَاكِبًا\n2. Hal Jumlah Fi'liyah: جَاءَ يَرْكُضُ\n3. Hal Jumlah Ismiyah: جَاءَ وَهُوَ يَبْتَسِمُ\n4. Hal Syibhul Jumlah: رَأَيْتُهُ فِي السُّوقِ",
                highlight = "Hal menjawab pertanyaan 'Bagaimana keadaannya saat itu?'"
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "شَرِبْتُ المَاءَ بَارِدًا",
                transliteration = "Syaribtu al-maa'a baaridan",
                translation = "Saya minum air dalam keadaan dingin",
                analysis = "بارداً = Hal (manshub), menjelaskan keadaan الماءَ (air) saat diminum, yaitu dalam keadaan dingin.",
                wordByWord = listOf(
                    WordAnalysis("شَرِبْتُ", "saya minum", "Fi'il Madhi + Fa'il", ""),
                    WordAnalysis("المَاءَ", "air", "Maf'ul Bih (Shahib al-Hal)", "manshub bi fathah"),
                    WordAnalysis("بَارِدًا", "dalam keadaan dingin", "Hal", "manshub bi fathah")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("l8q1", "l8", "Shahib al-Hal (pemilik hal) harus...", "", QuizType.MULTIPLE_CHOICE,
                listOf("Nakirah", "Ma'rifah", "Manshub", "Mabni"), 1, "Shahib al-Hal harus Ma'rifah (diketahui/dikenal)."),
            QuizQuestion("l8q2", "l8", "'جاءتْ فاطمةُ ضاحكةً' — Hal-nya:", "", QuizType.MULTIPLE_CHOICE,
                listOf("جاءت", "فاطمة", "ضاحكةً", "Tidak ada"), 2, "ضاحكةً (tertawa) adalah Hal, menjelaskan keadaan فاطمة saat datang."),
            QuizQuestion("l8q3", "l8", "Pernyataan: Kata yang menjadi Hal selalu ber-i'rab Manshub dan berbentuk Nakirah.", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 0, "Benar! Berbeda dengan Na'at yang mengikuti Man'ut, Hal selalu nakirah dan manshub."),
            QuizQuestion("l8q4", "l8", "Susun kalimat: 'Saya minum air dalam keadaan dingin'", "", QuizType.ARRANGE_SENTENCE,
                listOf("شَرِبْتُ", "المَاءَ", "بَارِدًا"), 0, "شَرِبْتُ (Fi'il + Fa'il) + المَاءَ (Maf'ul Bih/Shahib al-Hal) + بَارِدًا (Hal manshub).",
                acceptedOrders = listOf(listOf(1, 0, 2), listOf(0, 2, 1), listOf(2, 0, 1)))
        )
    )

    private fun lessonMustatsna() = Lesson(
        id = "l9",
        levelId = "lanjutan",
        title = "Istitsna' (Pengecualian)",
        titleAr = "الاستثناء",
        order = 9,
        summary = "Cara mengecualikan sesuatu dari hukum umum menggunakan إلَّا dan sejenisnya.",
        sections = listOf(
            LessonSection(
                title = "Pengertian & Alat Istitsna'",
                content = "Istitsna' (الاستثناء) adalah mengeluarkan satu unsur (Mustatsna) dari hukum umum (Mustatsna Minhu) menggunakan alat pengecualian.\n\nAlat Istitsna': إِلَّا، غَيْر، سِوَى، عَدَا، خَلَا، حَاشَا.",
                arabicText = "حَضَرَ الطُّلَّابُ إِلَّا طَالِبًا"
            ),
            LessonSection(
                title = "3 Hukum Mustatsna dengan إِلَّا",
                content = "1. Istitsna' Tam Mujab (sempurna positif):\n   جَاءَ القَوْمُ إِلَّا زَيْدًا → Mustatsna WAJIB MANSHUB\n\n2. Istitsna' Tam Manfi (sempurna negatif):\n   مَا جَاءَ القَوْمُ إِلَّا زَيْدًا / زَيْدٌ → Boleh manshub atau mengikuti badal\n\n3. Istitsna' Naqish Manfi (tidak sempurna negatif):\n   مَا جَاءَ إِلَّا زَيْدٌ → Mengikuti i'rab sesuai posisinya (di sini: fa'il marfu')",
                highlight = "Kalimat positif sempurna → wajib manshub setelah إِلَّا"
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "حَضَرَ الطُّلَّابُ إِلَّا طَالِبًا",
                transliteration = "Hadhara ath-thullabu illa thaaliban",
                translation = "Para murid hadir kecuali seorang murid",
                analysis = "Istitsna' tam mujab (sempurna positif). طالباً = Mustatsna, wajib manshub bi fathah.",
                wordByWord = listOf(
                    WordAnalysis("حَضَرَ", "hadir", "Fi'il Madhi", ""),
                    WordAnalysis("الطُّلَّابُ", "para murid", "Fa'il (Mustatsna Minhu)", "marfu' bi dhammah"),
                    WordAnalysis("إِلَّا", "kecuali", "Adat Istitsna'", ""),
                    WordAnalysis("طَالِبًا", "seorang murid", "Mustatsna", "manshub bi fathah")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("l9q1", "l9", "Dalam istitsna' tam mujab, mustatsna hukumnya:", "", QuizType.MULTIPLE_CHOICE,
                listOf("Marfu'", "Wajib Manshub", "Majrur", "Bebas"), 1, "Dalam istitsna' tam mujab (sempurna positif), mustatsna wajib manshub."),
            QuizQuestion("l9q2", "l9", "Dalam kalimat 'مَا جَاءَ إِلَّا زَيْدٌ', apa i'rab kata 'زَيْدٌ'?", "مَا جَاءَ إِلَّا زَيْدٌ", QuizType.GUESS_IRAB,
                listOf("Mustatsna Manshub", "Fa'il Marfu'", "Maf'ul Bih", "Badal Majrur"),
                1, "Ini adalah Istitsna' Naqish Manfi (Mustatsna Minhu tidak disebut), sehingga زَيْدٌ mengikuti posisi aslinya sebagai Fa'il (Marfu')."),
            QuizQuestion("l9q3", "l9", "Pernyataan: Jika Mustatsna Minhu tidak disebutkan dan kalimatnya negatif, maka kata setelah إِلَّا di-i'rab sesuai posisinya di kalimat.", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 0, "Benar! Itu disebut Istitsna' Naqish (Mufarragh), seolah-olah إِلَّا tidak ada."),
            QuizQuestion("l9q4", "l9", "Susun kalimat: 'Para murid hadir kecuali seorang murid'", "", QuizType.ARRANGE_SENTENCE,
                listOf("حَضَرَ", "الطُّلَّابُ", "إِلَّا", "طَالِبًا"), 0, "حَضَرَ الطُّلَّابُ إِلَّا طَالِبًا (طَالِبًا wajib manshub karena Tam Mujab).")
        )
    )

    private fun lessonMafulMuthlaqLiajlih() = Lesson(
        id = "l10",
        levelId = "lanjutan",
        title = "Maf'ul Muthlaq & Maf'ul Li-ajlih",
        titleAr = "المفعول المطلق والمفعول لأجله",
        order = 10,
        summary = "Dua isim manshub penting: Maf'ul Muthlaq (penegas/penjelas fi'il) dan Maf'ul Li-ajlih (alasan terjadinya perbuatan).",
        sections = listOf(
            LessonSection(
                title = "Maf'ul Muthlaq (المفعول المطلق)",
                content = "Maf'ul Muthlaq adalah mashdar manshub yang disebutkan setelah fi'il dari akar kata yang sama.\n\n3 Fungsinya:\n1. Penguat makna (Mu'akkid): حَفِظْتُ الدَّرْسَ حِفْظًا (Saya benar-benar menghafal pelajaran).\n2. Penjelas jenis (Mubayyin lin-nau'): سِرْتُ سَيْرَ الصَّالِحِينَ (Saya berjalan seperti jalannya orang shalih).\n3. Penjelas jumlah (Mubayyin lil-'adad): ضَرَبْتُهُ ضَرْبَتَيْنِ (Saya memukulnya dua kali).",
                arabicText = "حَفِظْتُ الدَّرْسَ حِفْظًا",
                highlight = "Maf'ul Muthlaq = mashdar manshub satu akar kata dengan fi'ilnya"
            ),
            LessonSection(
                title = "Maf'ul Li-ajlih (المفعول لأجله)",
                content = "Maf'ul Li-ajlih adalah mashdar manshub yang menjelaskan SEBAB atau TUJUAN terjadinya suatu perbuatan (menjawab pertanyaan: mengapa?).\n\nContoh:\n• قُمْتُ احْتِرَامًا لِلْأُسْتَاذِ (Saya berdiri karena menghormati ustadz)\n• أَتَعَلَّمُ النَّحْوَ طَلَبًا لِلْعِلْمِ (Saya belajar nahwu demi mencari ilmu)\n• تَصَدَّقْتُ ابْتِغَاءَ مَرْضَاةِ اللَّهِ (Saya bersedekah karena mengharap ridha Allah)",
                arabicText = "قُمْتُ احْتِرَامًا لِلْأُسْتَاذِ",
                highlight = "Maf'ul Li-ajlih menjawab pertanyaan 'Mengapa perbuatan itu dilakukan?'"
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "اِجْتَهَدَ الطَّالِبُ اجْتِهَادًا رَغْبَةً فِي النَّجَاحِ",
                transliteration = "Ijtahada ath-thaalibu ijtihaadan raghbatan fin najaahi",
                translation = "Murid itu bersungguh-sungguh dengan sungguh-sungguh karena menginginkan kesuksesan",
                analysis = "اجْتِهَادًا = Maf'ul Muthlaq (menguatkan fi'il اِجْتَهَدَ). رَغْبَةً = Maf'ul Li-ajlih (menjelaskan alasan bersungguh-sungguh).",
                wordByWord = listOf(
                    WordAnalysis("اِجْتَهَدَ", "bersungguh-sungguh", "Fi'il Madhi", ""),
                    WordAnalysis("الطَّالِبُ", "murid itu", "Fa'il", "marfu' bi dhammah"),
                    WordAnalysis("اجْتِهَادًا", "dengan sungguh-sungguh", "Maf'ul Muthlaq", "manshub bi fathah"),
                    WordAnalysis("رَغْبَةً", "karena ingin", "Maf'ul Li-ajlih", "manshub bi fathah"),
                    WordAnalysis("فِي النَّجَاحِ", "pada kesuksesan", "Jar wa Majrur", "majrur bi kasrah")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("l10q1", "l10", "Pada kalimat 'فَرِحْتُ فَرَحًا شَدِيدًا', kata 'فَرَحًا' berkedudukan sebagai:", "", QuizType.MULTIPLE_CHOICE,
                listOf("Maf'ul Bih", "Maf'ul Muthlaq", "Maf'ul Li-ajlih", "Fa'il"), 1, "فَرَحًا adalah mashdar manshub yang berasal dari akar kata yang sama dengan فَرِحْتُ, sehingga menjadi Maf'ul Muthlaq."),
            QuizQuestion("l10q2", "l10", "Pada kalimat 'سَافَرْتُ طَلَبًا لِلْعِلْمِ', kata 'طَلَبًا' disebut:", "", QuizType.MULTIPLE_CHOICE,
                listOf("Maf'ul Li-ajlih", "Maf'ul Muthlaq", "Hal", "Na'at"), 0, "طَلَبًا (karena mencari) menjelaskan tujuan/sebab safar, sehingga merupakan Maf'ul Li-ajlih (manshub)."),
            QuizQuestion("l10q3", "l10", "Susun kalimat: 'Saya benar-benar menghafal pelajaran'", "", QuizType.ARRANGE_SENTENCE,
                listOf("حَفِظْتُ", "الدَّرْسَ", "حِفْظًا"), 0, "حَفِظْتُ (Fi'il + Fa'il) + الدَّرْسَ (Maf'ul Bih) + حِفْظًا (Maf'ul Muthlaq).",
                acceptedOrders = listOf(listOf(1, 0, 2), listOf(0, 2, 1))),
            QuizQuestion("l10q4", "l10", "Pernyataan: Maf'ul Li-ajlih menjelaskan alasan atau tujuan terjadinya suatu perbuatan.", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 0, "Benar! Seperti قُمْتُ احْتِرَامًا لِلْأُسْتَاذِ (berdiri karena menghormati ustadz).")
        )
    )

    private fun lessonZharaf() = Lesson(
        id = "l11",
        levelId = "lanjutan",
        title = "Zharaf Zaman & Makan (Maf'ul Fih)",
        titleAr = "ظرف الزمان والمكان",
        order = 11,
        summary = "Keterangan waktu (Zharaf Zaman) dan keterangan tempat (Zharaf Makan) yang ber-i'rab manshub.",
        sections = listOf(
            LessonSection(
                title = "Zharaf Zaman (Keterangan Waktu)",
                content = "Zharaf Zaman adalah isim manshub yang menunjukkan waktu terjadinya perbuatan (mengandung makna فِي = pada).\n\nContoh populer:\n• اليَوْمَ (hari ini), غَدًا (besok), أَمْسِ (kemarin — mabni kasrah)\n• صَبَاحًا (pagi hari), مَسَاءً (sore hari), لَيْلًا (malam hari)\n• قَبْلَ (sebelum), بَعْدَ (sesudah), حِينَ (ketika)\n\nContoh: سَأُسَافِرُ غَدًا (Saya akan bepergian besok).",
                arabicText = "صُمْتُ اليَوْمَ وَسَأُفْطِرُ مَسَاءً",
                highlight = "Zharaf Zaman menerangkan 'kapan' perbuatan terjadi"
            ),
            LessonSection(
                title = "Zharaf Makan (Keterangan Tempat)",
                content = "Zharaf Makan adalah isim manshub yang menunjukkan tempat terjadinya perbuatan.\n\nContoh populer:\n• أَمَامَ (di depan), خَلْفَ / وَرَاءَ (di belakang)\n• فَوْقَ (di atas), تَحْتَ (di bawah)\n• يَمِينَ (di kanan), شِمَالَ (di kiri)\n• عِنْدَ (di sisi/dekat), بَيْنَ (di antara), حَوْلَ (di sekitar)\n\nCatatan: Kata setelah Zharaf biasanya menjadi Mudhaf Ilaih (Majrur). Contoh: الكِتَابُ فَوْقَ المَكْتَبِ.",
                highlight = "Isim setelah zharaf seperti أَمَامَ / فَوْقَ menjadi Mudhaf Ilaih (majrur)"
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "جَلَسَ الطَّالِبُ أَمَامَ الأُسْتَاذِ صَبَاحًا",
                transliteration = "Jalasa ath-thaalibu amaama al-ustaadzi shabaahan",
                translation = "Murid itu duduk di depan ustadz pada pagi hari",
                analysis = "أَمَامَ = Zharaf Makan (manshub), الأُسْتَاذِ = Mudhaf Ilaih (majrur), صَبَاحًا = Zharaf Zaman (manshub).",
                wordByWord = listOf(
                    WordAnalysis("جَلَسَ", "duduk", "Fi'il Madhi", ""),
                    WordAnalysis("الطَّالِبُ", "murid itu", "Fa'il", "marfu' bi dhammah"),
                    WordAnalysis("أَمَامَ", "di depan", "Zharaf Makan", "manshub bi fathah"),
                    WordAnalysis("الأُسْتَاذِ", "ustadz", "Mudhaf Ilaih", "majrur bi kasrah"),
                    WordAnalysis("صَبَاحًا", "pada pagi hari", "Zharaf Zaman", "manshub bi fathah")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("l11q1", "l11", "Manakah yang termasuk Zharaf Zaman?", "", QuizType.MULTIPLE_CHOICE,
                listOf("فَوْقَ", "أَمَامَ", "لَيْلًا", "تَحْتَ"), 2, "لَيْلًا (pada malam hari) adalah keterangan waktu (Zharaf Zaman)."),
            QuizQuestion("l11q2", "l11", "Pada frasa 'تَحْتَ الشَّجَرَةِ' (di bawah pohon), bagaimana i'rab kata 'الشَّجَرَةِ'?", "", QuizType.MULTIPLE_CHOICE,
                listOf("Marfu'", "Manshub", "Majrur sebagai Mudhaf Ilaih", "Majzum"), 2, "Kata setelah Zharaf Makan seperti تَحْتَ menjadi Mudhaf Ilaih sehingga wajib majrur."),
            QuizQuestion("l11q3", "l11", "Pernyataan: Zharaf Zaman dan Zharaf Makan termasuk kelompok Manshubat (Maf'ul Fih).", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 0, "Benar! Keduanya ber-i'rab Manshub selama mengandung makna فِي (pada)."),
            QuizQuestion("l11q4", "l11", "Susun frasa: 'Di atas meja'", "", QuizType.ARRANGE_SENTENCE,
                listOf("فَوْقَ", "المَكْتَبِ"), 0, "فَوْقَ (Zharaf Makan manshub) + المَكْتَبِ (Mudhaf Ilaih majrur).")
        )
    )

    private fun lessonMunada() = Lesson(
        id = "l12",
        levelId = "lanjutan",
        title = "Munada (Kata Panggilan)",
        titleAr = "المنادى",
        order = 12,
        summary = "Kaidah memanggil seseorang atau sesuatu menggunakan huruf nida' (يَا dan sejenisnya) beserta 5 hukum i'rabnya.",
        sections = listOf(
            LessonSection(
                title = "Pengertian & Huruf Nida'",
                content = "Munada adalah isim yang disebut setelah huruf panggilan (Huruf Nida').\n\nHuruf Nida' utama: يَا (wahai — paling umum), أَيَا / هَيَا (untuk jauh), أَيْ / أَ (untuk dekat).",
                arabicText = "يَا مُحَمَّدُ | يَا عَبْدَ اللَّهِ"
            ),
            LessonSection(
                title = "5 Hukum I'rab Munada",
                content = "A. Mabni atas tanda rafa'-nya (tanpa tanwin):\n1. Mufrad 'Alam (nama diri 1 kata): يَا مُحَمَّدُ! يَا زَيْدُ!\n2. Nakirah Maqshudah (ditujukan ke orang tertentu): يَا رَجُلُ!\n\nB. Manshub:\n3. Mudhaf: يَا عَبْدَ اللَّهِ! يَا رَسُولَ اللَّهِ!\n4. Syabih bil Mudhaf: يَا طَالِعًا جَبَلًا!\n5. Nakirah Ghairu Maqshudah (umum): يَا غَافِلًا تَنَبَّهْ!",
                highlight = "Nama 1 kata: يَا مُحَمَّدُ (dhammah tanpa tanwin). Mudhaf: يَا عَبْدَ اللَّهِ (fathah)"
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "يَا طَالِبَ العِلْمِ اجْتَهِدْ",
                transliteration = "Yaa thaaliba al-'ilmi ijtahid",
                translation = "Wahai penuntut ilmu, bersungguh-sungguhlah!",
                analysis = "طَالِبَ adalah Munada Mudhaf, maka hukumnya Manshub dengan fathah. العِلْمِ adalah Mudhaf Ilaih.",
                wordByWord = listOf(
                    WordAnalysis("يَا", "wahai", "Huruf Nida'", ""),
                    WordAnalysis("طَالِبَ", "penuntut", "Munada Mudhaf", "manshub bi fathah"),
                    WordAnalysis("العِلْمِ", "ilmu", "Mudhaf Ilaih", "majrur bi kasrah"),
                    WordAnalysis("اجْتَهِدْ", "bersungguh-sungguhlah", "Fi'il Amr", "mabni 'alas sukun")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("l12q1", "l12", "Bagaimana penulisan panggilan yang benar untuk 'خَالِدٌ'?", "", QuizType.MULTIPLE_CHOICE,
                listOf("يَا خَالِدٌ", "يَا خَالِدُ", "يَا خَالِدًا", "يَا خَالِدٍ"), 1, "خَالِد adalah Munada Mufrad 'Alam, sehingga mabni atas dhammah tanpa tanwin: يَا خَالِدُ."),
            QuizQuestion("l12q2", "l12", "Pada panggilan 'يَا رَسُولَ اللَّهِ', mengapa 'رَسُولَ' berharakat fathah?", "", QuizType.MULTIPLE_CHOICE,
                listOf("Karena Munada Mufrad 'Alam", "Karena Munada Mudhaf (wajib manshub)", "Karena Nakirah Maqshudah", "Karena Fi'il"),
                1, "رَسُولَ اللَّهِ berbentuk Mudhaf-Mudhaf Ilaih, sehingga Munada-nya wajib Manshub."),
            QuizQuestion("l12q3", "l12", "Pernyataan: Munada Mufrad 'Alam (seperti يَا مُحَمَّدُ) diakhiri dengan tanwin (يَا مُحَمَّدٌ).", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 1, "Salah. Munada Mufrad 'Alam mabni atas dhammah TANPA tanwin: يَا مُحَمَّدُ."),
            QuizQuestion("l12q4", "l12", "Susun kalimat seruan: 'Wahai penuntut ilmu, bersungguh-sungguhlah!'", "", QuizType.ARRANGE_SENTENCE,
                listOf("يَا", "طَالِبَ", "العِلْمِ", "اجْتَهِدْ"), 0, "يَا (Huruf Nida') + طَالِبَ (Munada Mudhaf manshub) + العِلْمِ (Mudhaf Ilaih) + اجْتَهِدْ.",
                acceptedOrders = listOf(listOf(3, 0, 1, 2)))
        )
    )

    private fun lessonAdadMadud() = Lesson(
        id = "l13",
        levelId = "lanjutan",
        title = "'Adad dan Ma'dud (Bilangan)",
        titleAr = "العدد والمعدود",
        order = 13,
        summary = "Aturan kesesuaian jenis (mudzakkar/mu'annats) dan i'rab antara bilangan ('Adad) dan benda yang dihitung (Ma'dud).",
        sections = listOf(
            LessonSection(
                title = "Kaidah Bilangan 1–10",
                content = "• Angka 1 & 2: Sesuai jenis dengan benda yang dihitung (berposisi sebagai Na'at).\n  Contoh: كِتَابٌ وَاحِدٌ (1 buku lk), مَجَلَّةٌ وَاحِدَةٌ (1 majalah pr).\n\n• Angka 3–10: BERLAWANAN JENIS (jika benda mudzakkar maka bilangan pakai ة, jika benda mu'annats maka bilangan tanpa ة), dan Ma'dud-nya berbentuk JAMAK MAJRUR (sebagai Mudhaf Ilaih).\n  Contoh:\n  - ثَلَاثَةُ كُتُبٍ (3 buku — كِتَابٌ mudzakkar → ثَلَاثَةُ pakai ة)\n  - ثَلَاثُ سَيَّارَاتٍ (3 mobil — سَيَّارَةٌ mu'annats → ثَلَاثُ tanpa ة)",
                arabicText = "ثَلَاثَةُ كُتُبٍ | ثَلَاثُ سَيَّارَاتٍ",
                highlight = "Angka 3–10: jenisnya berlawanan dengan bentuk mufrad Ma'dud, dan Ma'dud-nya Jamak Majrur"
            ),
            LessonSection(
                title = "Kaidah Bilangan 11–99 dan 100/1000",
                content = "• Angka 11–99: Ma'dud-nya selalu MUFRAD MANSHUB (sebagai Tamyiz).\n  Contoh: أَحَدَ عَشَرَ كَوْكَبًا (11 bintang), عِشْرُونَ طَالِبًا (20 murid).\n\n• Angka 100 (مِائَةُ) & 1000 (أَلْفُ) beserta kelipatannya: Ma'dud-nya selalu MUFRAD MAJRUR (sebagai Mudhaf Ilaih).\n  Contoh: مِائَةُ كِتَابٍ (100 buku), أَلْفُ شَهْرٍ (1000 bulan).",
                highlight = "11–99 → Mufrad Manshub | 100 & 1000 → Mufrad Majrur"
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "عِنْدِي خَمْسَةُ أَقْلَامٍ وَعِشْرُونَ كِتَابًا",
                transliteration = "'Indii khamsatu aqlaamin wa 'isyruuna kitaaban",
                translation = "Saya memiliki 5 pena dan 20 buku",
                analysis = "قَلَمٌ adalah mudzakkar, maka angka 5 memakai ة (خَمْسَةُ) dan أَقْلَامٍ berbentuk jamak majrur. Angka 20 (عِشْرُونَ) diikuti mufrad manshub (كِتَابًا).",
                wordByWord = listOf(
                    WordAnalysis("عِنْدِي", "di sisiku / saya punya", "Zharaf + Dhamir (Khabar Muqaddam)", ""),
                    WordAnalysis("خَمْسَةُ", "lima", "Mubtada Mu'akhkhar + Mudhaf", "marfu' bi dhammah"),
                    WordAnalysis("أَقْلَامٍ", "pena-pena", "Mudhaf Ilaih (Ma'dud 3-10)", "majrur bi kasrah"),
                    WordAnalysis("وَ", "dan", "Huruf Athaf", ""),
                    WordAnalysis("عِشْرُونَ", "dua puluh", "Ma'thuf", "marfu' bi wawu"),
                    WordAnalysis("كِتَابًا", "buku", "Tamyiz (Ma'dud 11-99)", "manshub bi fathah")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("l13q1", "l13", "Terjemahan Arab yang tepat untuk '4 murid laki-laki' (طَالِبٌ) adalah:", "", QuizType.MULTIPLE_CHOICE,
                listOf("أَرْبَعُ طُلَّابٍ", "أَرْبَعَةُ طُلَّابٍ", "أَرْبَعَةُ طَالِبًا", "أَرْبَعُ طَالِبٍ"),
                1, "طَالِبٌ adalah mudzakkar, maka bilangan 4 berlawanan jenis (أَرْبَعَةُ) dan ma'dud-nya jamak majrur (طُلَّابٍ)."),
            QuizQuestion("l13q2", "l13", "Bagaimana bentuk kata 'سَنَةٌ' (tahun) setelah angka 100 (مِائَةُ)?", "", QuizType.MULTIPLE_CHOICE,
                listOf("مِائَةُ سَنَةً", "مِائَةُ سَنَوَاتٍ", "مِائَةُ سَنَةٍ", "مِائَةُ سَنَةٌ"),
                2, "Ma'dud untuk angka 100 (مِائَةُ) dan 1000 (أَلْفُ) selalu berbentuk Mufrad Majrur: مِائَةُ سَنَةٍ."),
            QuizQuestion("l13q3", "l13", "Pernyataan: Untuk bilangan 3 sampai 10, jenis bilangan berlawanan dengan bentuk mufrad benda yang dihitung.", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 0, "Benar! Contoh: ثَلَاثَةُ كُتُبٍ (كِتَابٌ mudzakkar → ثَلَاثَةُ pakai ة)."),
            QuizQuestion("l13q4", "l13", "Susun frasa bilangan: 'Dua puluh buku'", "", QuizType.ARRANGE_SENTENCE,
                listOf("عِشْرُونَ", "كِتَابًا"), 0, "Untuk bilangan 11–99, Ma'dud berbentuk Mufrad Manshub (Tamyiz): عِشْرُونَ كِتَابًا.")
        )
    )

    private fun lessonLaaNafiyahLilJinsi() = Lesson(
        id = "l14",
        levelId = "lanjutan",
        title = "Laa Nafiyah lil-Jinsi",
        titleAr = "لا النافية للجنس",
        order = 14,
        summary = "Huruf لَا yang meniadakan seluruh jenis/kategori secara mutlak dan beramal seperti إِنَّ.",
        sections = listOf(
            LessonSection(
                title = "Pengertian & Amalan",
                content = "Laa Nafiyah lil-Jinsi (لا النافية للجنس) adalah huruf لَا yang bermakna 'tidak ada satu pun...' secara menyeluruh. Ia beramal seperti إِنَّ: menashabkan Isim dan merafa'kan Khabar.\n\nSyarat utama:\n1. Isim dan Khabarnya harus NAKIRAH.\n2. Tidak ada pemisah antara لَا dan Isimnya.\n3. Tidak didahului huruf jar.\n\nContoh terkenal: لَا إِلَهَ إِلَّا اللَّهُ (Tidak ada tuhan yang berhak disembah selain Allah).",
                arabicText = "لَا رَجُلَ فِي الدَّارِ | لَا إِكْرَاهَ فِي الدِّينِ",
                highlight = "Laa Nafiyah lil-Jinsi beramal seperti إِنَّ: Isimnya manshub, Khabarnya marfu'"
            ),
            LessonSection(
                title = "3 Bentuk Isim Laa",
                content = "1. Mufrad (1 kata, bukan mudhaf): Mabni atas tanda nashabnya (fathah tanpa tanwin).\n   Contoh: لَا طَالِبَ كَسْلَانٌ (Tidak ada satu murid pun yang malas).\n\n2. Mudhaf: Manshub secara mu'rab.\n   Contoh: لَا طَالِبَ عِلْمٍ مَذْمُومٌ (Tidak ada penuntut ilmu yang tercela).\n\n3. Syabih bil Mudhaf: Manshub dengan tanwin.\n   Contoh: لَا طَالِعًا جَبَلًا حَاضِرٌ."
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "لَا طَالِبَ عِلْمٍ مَذْمُومٌ",
                transliteration = "Laa thaaliba 'ilmin madzmuumun",
                translation = "Tidak ada seorang penuntut ilmu pun yang tercela",
                analysis = "لَا = Laa Nafiyah lil-Jinsi. طَالِبَ = Isim Laa (Mudhaf, manshub). عِلْمٍ = Mudhaf Ilaih (majrur). مَذْمُومٌ = Khabar Laa (marfu').",
                wordByWord = listOf(
                    WordAnalysis("لَا", "tidak ada", "Laa Nafiyah lil-Jinsi", ""),
                    WordAnalysis("طَالِبَ", "penuntut", "Isim Laa (Mudhaf)", "manshub bi fathah"),
                    WordAnalysis("عِلْمٍ", "ilmu", "Mudhaf Ilaih", "majrur bi kasrah"),
                    WordAnalysis("مَذْمُومٌ", "tercela", "Khabar Laa", "marfu' bi dhammah")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("l14q1", "l14", "Laa Nafiyah lil-Jinsi beramal seperti:", "", QuizType.MULTIPLE_CHOICE,
                listOf("Kana wa Akhwatuha", "Inna wa Akhwatuha", "Huruf Jar", "Amil Jazm"),
                1, "Laa Nafiyah lil-Jinsi menashabkan Isim dan merafa'kan Khabar seperti Inna wa Akhwatuha."),
            QuizQuestion("l14q2", "l14", "Dalam kalimat 'لَا إِكْرَاهَ فِي الدِّينِ', bagaimana i'rab kata 'إِكْرَاهَ'?", "لَا إِكْرَاهَ فِي الدِّينِ", QuizType.GUESS_IRAB,
                listOf("Isim Laa, mabni 'alal fath", "Fa'il, marfu'", "Maf'ul Bih", "Badal"),
                0, "إِكْرَاهَ adalah Isim Laa mufrad, sehingga mabni atas fathah tanpa tanwin."),
            QuizQuestion("l14q3", "l14", "Pernyataan: Isim dan Khabar dari Laa Nafiyah lil-Jinsi harus berupa Isim Nakirah.", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 0, "Benar! Salah satu syarat beramalnya Laa Nafiyah lil-Jinsi adalah isim dan khabarnya harus nakirah."),
            QuizQuestion("l14q4", "l14", "Susun kalimat: 'Tidak ada keraguan di dalamnya'", "", QuizType.ARRANGE_SENTENCE,
                listOf("لَا", "رَيْبَ", "فِيهِ"), 0, "Susunan yang benar: لَا رَيْبَ فِيهِ.")
        )
    )

    private fun lessonKaadaWaAkhwatuha() = Lesson(
        id = "l15",
        levelId = "lanjutan",
        title = "Kaada wa Akhwatuha",
        titleAr = "كاد وأخواتها",
        order = 15,
        summary = "Kata kerja Muqarabah (hampir), Raja' (semoga), dan Syuru' (mulai) yang beramal seperti Kaana.",
        sections = listOf(
            LessonSection(
                title = "3 Kelompok Kaada wa Akhwatuha",
                content = "Kaada wa Akhwatuha adalah fi'il-fi'il naqish yang beramal seperti كَانَ (merafa'kan Isim, menashabkan Khabar), tetapi Khabarnya WAJIB berupa Jumlah Fi'liyah (Fi'il Mudhari').\n\n1. Af'alul Muqarabah (makna hampir): كَادَ، أَوْشَكَ\n   كَادَ الطَّالِبُ يَنْجَحُ (Murid itu hampir lulus)\n\n2. Af'alur Raja' (makna harapan/semoga): عَسَى\n   عَسَى اللَّهُ أَنْ يَأْتِيَ بِالفَتْحِ (Semoga Allah mendatangkan kemenangan)\n\n3. Af'alus Syuru' (makna mulai): بَدَأَ، شَرَعَ، أَخَذَ، جَعَلَ\n   بَدَأَ المُعَلِّمُ يَشْرَحُ الدَّرْسَ (Guru mulai menjelaskan pelajaran)",
                arabicText = "كَادَ المَطَرُ يَنْزِلُ | بَدَأَ الطَّالِبُ يَقْرَأُ",
                highlight = "Khabar Kaada wa Akhwatuha wajib berupa Fi'il Mudhari'"
            ),
            LessonSection(
                title = "Hukum Memakai أَنْ pada Khabarnya",
                content = "• Sering memakai أَنْ: عَسَى dan أَوْشَكَ (عَسَى أَنْ يَنْجَحَ)\n• Jarang memakai أَنْ: كَادَ (كَادَ يَنْجَحُ)\n• DILARANG memakai أَنْ: Af'alus Syuru' (بَدَأَ يَكْتُبُ — tidak boleh بَدَأَ أَنْ يَكْتُبَ)."
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "شَرَعَ الطَّالِبُ يَكْتُبُ الدَّرْسَ",
                transliteration = "Syara'a ath-thaalibu yaktubu ad-darsa",
                translation = "Murid itu mulai menulis pelajaran",
                analysis = "شَرَعَ = Fi'il Syuru' (beramal seperti Kaana). الطَّالِبُ = Isim Syara'a (marfu'). يَكْتُبُ الدَّرْسَ = Jumlah Fi'liyah pada posisi nashab sebagai Khabar Syara'a.",
                wordByWord = listOf(
                    WordAnalysis("شَرَعَ", "mulai", "Fi'il Syuru' (Naqish)", ""),
                    WordAnalysis("الطَّالِبُ", "murid itu", "Isim Syara'a", "marfu' bi dhammah"),
                    WordAnalysis("يَكْتُبُ", "menulis", "Fi'il Mudhari' (Khabar)", "marfu' bi dhammah"),
                    WordAnalysis("الدَّرْسَ", "pelajaran", "Maf'ul Bih", "manshub bi fathah")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("l15q1", "l15", "Khabar dari Kaada wa Akhwatuha wajib berbentuk:", "", QuizType.MULTIPLE_CHOICE,
                listOf("Isim Mufrad", "Jar Majrur", "Jumlah Fi'liyah dengan Fi'il Mudhari'", "Isim Dhamir"),
                2, "Berbeda dengan Kaana biasa, khabar Kaada wa Akhwatuha wajib berupa Jumlah Fi'liyah (Fi'il Mudhari')."),
            QuizQuestion("l15q2", "l15", "Manakah yang termasuk Af'alus Syuru' (bermakna 'mulai')?", "", QuizType.MULTIPLE_CHOICE,
                listOf("عَسَى", "كَادَ", "شَرَعَ", "لَيْسَ"),
                2, "شَرَعَ، بَدَأَ، أَخَذَ adalah Af'alus Syuru' yang bermakna mulai."),
            QuizQuestion("l15q3", "l15", "Pernyataan: Af'alus Syuru' (seperti بَدَأَ dan شَرَعَ) boleh menggunakan أَنْ sebelum fi'il mudhari'-nya.", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 1, "Salah. Af'alus Syuru' dilarang memakai أَنْ karena bermakna mulai saat ini juga."),
            QuizQuestion("l15q4", "l15", "Susun kalimat: 'Guru itu mulai membaca'", "", QuizType.ARRANGE_SENTENCE,
                listOf("بَدَأَ", "المُعَلِّمُ", "يَقْرَأُ"), 0, "بَدَأَ (Fi'il Syuru') + المُعَلِّمُ (Isim Bada'a marfu') + يَقْرَأُ (Khabar Fi'il Mudhari').",
                acceptedOrders = listOf(listOf(1, 0, 2)))
        )
    )

    private fun lessonMafulMaah() = Lesson(
        id = "l16",
        levelId = "lanjutan",
        title = "Maf'ul Ma'ah",
        titleAr = "المفعول معه",
        order = 16,
        summary = "Isim manshub setelah Wawu Ma'iyyah (وَ bermakna 'bersama/menyertai') untuk menunjukkan kebersamaan.",
        sections = listOf(
            LessonSection(
                title = "Pengertian Maf'ul Ma'ah",
                content = "Maf'ul Ma'ah (المفعول معه) adalah isim manshub yang terletak setelah huruf وَ (Wawu Ma'iyyah) yang bermakna 'bersama' atau 'diiringi'.\n\nContoh:\n• سِرْتُ وَالنَّهْرَ (Saya berjalan menyusuri/bersama sungai)\n• اِسْتَيْقَظْتُ وَطُلُوعَ الفَجْرِ (Saya bangun bersamaan dengan terbitnya fajar)",
                arabicText = "سِرْتُ وَالنِّيلَ | سَافَرَ أَخِي وَطُلُوعَ الشَّمْسِ",
                highlight = "Wawu Ma'iyyah bermakna 'bersama/menyertai', bukan 'dan'"
            ),
            LessonSection(
                title = "Bedanya Wawu Ma'iyyah dan Wawu Athaf",
                content = "• Jika kata setelah وَ bisa ikut melakukan perbuatan → boleh Athaf (marfu'):\n  جَاءَ زَيْدٌ وَعَمْرٌو (Zaid dan Amr datang — keduanya datang).\n\n• Jika kata setelah وَ TIDAK mungkin ikut melakukan perbuatan → wajib Maf'ul Ma'ah (manshub):\n  مَشَيْتُ وَالشَّاطِئَ (Saya berjalan menyusuri pantai — pantai tidak ikut berjalan)."
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "مَشَى المُسَافِرُ وَالجَبَلَ",
                transliteration = "Masyaa al-musaafiru wal jabala",
                translation = "Musafir itu berjalan menyusuri gunung",
                analysis = "وَ di sini adalah Wawu Ma'iyyah (karena gunung tidak ikut berjalan). الجَبَلَ = Maf'ul Ma'ah, wajib manshub dengan fathah.",
                wordByWord = listOf(
                    WordAnalysis("مَشَى", "berjalan", "Fi'il Madhi", ""),
                    WordAnalysis("المُسَافِرُ", "musafir itu", "Fa'il", "marfu' bi dhammah"),
                    WordAnalysis("وَ", "menyertai/menyusuri", "Wawu Ma'iyyah", ""),
                    WordAnalysis("الجَبَلَ", "gunung", "Maf'ul Ma'ah", "manshub bi fathah")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("l16q1", "l16", "Hukum i'rab Maf'ul Ma'ah adalah:", "", QuizType.MULTIPLE_CHOICE,
                listOf("Marfu'", "Manshub", "Majrur", "Majzum"), 1, "Semua Maf'ul termasuk Maf'ul Ma'ah hukumnya Manshub."),
            QuizQuestion("l16q2", "l16", "Pada kalimat 'سِرْتُ وَالشَّاطِئَ', kata 'الشَّاطِئَ' berposisi sebagai:", "سِرْتُ وَالشَّاطِئَ", QuizType.GUESS_IRAB,
                listOf("Ma'thuf Marfu'", "Maf'ul Ma'ah Manshub", "Maf'ul Bih", "Zharaf Makan"),
                1, "Karena pantai tidak ikut berjalan, وَ adalah Wawu Ma'iyyah dan الشَّاطِئَ adalah Maf'ul Ma'ah (manshub)."),
            QuizQuestion("l16q3", "l16", "Pernyataan: Wawu Ma'iyyah bermakna 'bersamaan dengan' dan memanshubkan isim sesudahnya.", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 0, "Benar! Wawu Ma'iyyah menunjukkan penyertaan (مع) dan isim setelahnya manshub sebagai Maf'ul Ma'ah."),
            QuizQuestion("l16q4", "l16", "Susun kalimat: 'Saya bangun bersamaan dengan fajar'", "", QuizType.ARRANGE_SENTENCE,
                listOf("اِسْتَيْقَظْتُ", "وَ", "الفَجْرَ"), 0, "اِسْتَيْقَظْتُ (Fi'il + Fa'il) + وَ (Wawu Ma'iyyah) + الفَجْرَ (Maf'ul Ma'ah).")
        )
    )

    private fun lessonIsimFiil() = Lesson(
        id = "l17",
        levelId = "lanjutan",
        title = "Isim Fi'il",
        titleAr = "أسماء الأفعال",
        order = 17,
        summary = "Isim yang bermakna Fi'il (kata kerja), beramal seperti fi'il, tetapi tidak menerima tanda-tanda fi'il.",
        sections = listOf(
            LessonSection(
                title = "Pengertian & 3 Jenis Isim Fi'il",
                content = "Isim Fi'il (اسم الفعل) adalah kata yang mengandung makna fi'il dan dapat beramal seperti fi'il, namun tidak bisa diubah tashrifnya atau menerima tanda fi'il.\n\n1. Isim Fi'il Madhi (bermakna lampau):\n   • هَيْهَاتَ = jauh sekali (بَعُدَ)\n   • شَتَّانَ = sangat jauh berbeda (اِفْتَرَقَ)\n\n2. Isim Fi'il Mudhari' (bermakna kini):\n   • أُفٍّ = aku merasa kesal/bosan (أَتَضَجَّرُ)\n   • وَيْ = aku kagum/heran (أَعْجَبُ)\n\n3. Isim Fi'il Amr (bermakna perintah — paling sering dipakai):\n   • آمِينَ = kabulkanlah! (اِسْتَجِبْ)\n   • صَهْ = diamlah! (اُسْكُتْ)\n   • حَيَّ = marilah! (أَقْبِلْ) → حَيَّ عَلَى الصَّلَاةِ\n   • هَلُمَّ = kemarilah!",
                arabicText = "حَيَّ عَلَى الصَّلَاةِ | آمِينَ | هَيْهَاتَ",
                highlight = "Semua Isim Fi'il hukumnya MABNI (harakat akhirnya tetap)"
            ),
            LessonSection(
                title = "Amalan Isim Fi'il",
                content = "Sama seperti fi'il biasa, Isim Fi'il juga membutuhkan Fa'il (subjek) dan terkadang Maf'ul Bih (objek):\n• صَهْ! → Fa'ilnya dhamir mustatir أَنْتَ.\n• حَذَارِ الكَسَلَ! (Waspadalah terhadap kemalasan!) → الكَسَلَ adalah Maf'ul Bih manshub.\n• هَيْهَاتَ النَّجَاحُ بِدُونِ تَعَبٍ → النَّجَاحُ adalah Fa'il marfu'."
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "هَيْهَاتَ النَّجَاحُ بِلَا اجْتِهَادٍ",
                transliteration = "Hayhaata an-najaahu bilaa ijtihaadin",
                translation = "Jauh sekali kesuksesan tanpa kesungguhan",
                analysis = "هَيْهَاتَ = Isim Fi'il Madhi bermakna بَعُدَ (jauh sekali), mabni atas fathah. النَّجَاحُ = Fa'il dari هَيْهَاتَ, marfu' dengan dhammah.",
                wordByWord = listOf(
                    WordAnalysis("هَيْهَاتَ", "jauh sekali", "Isim Fi'il Madhi", "mabni 'alal fath"),
                    WordAnalysis("النَّجَاحُ", "kesuksesan", "Fa'il", "marfu' bi dhammah"),
                    WordAnalysis("بِلَا", "tanpa", "Huruf Jar + Laa", ""),
                    WordAnalysis("اجْتِهَادٍ", "kesungguhan", "Isim Majrur", "majrur bi kasrah")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("l17q1", "l17", "Apa makna dari Isim Fi'il Amr 'صَهْ'?", "", QuizType.MULTIPLE_CHOICE,
                listOf("Datanglah", "Diamlah", "Pergilah", "Kabulkanlah"), 1, "صَهْ adalah Isim Fi'il Amr yang bermakna اُسْكُتْ (diamlah!)."),
            QuizQuestion("l17q2", "l17", "Dalam kalimat 'هَيْهَاتَ الكَسَلُ', kata 'الكَسَلُ' berkedudukan sebagai:", "هَيْهَاتَ الكَسَلُ", QuizType.GUESS_IRAB,
                listOf("Maf'ul Bih", "Fa'il Marfu'", "Khabar", "Na'at"),
                1, "هَيْهَاتَ bermakna بَعُدَ (jauh), maka الكَسَلُ adalah Fa'il-nya yang ber-i'rab Marfu'."),
            QuizQuestion("l17q3", "l17", "Pernyataan: Kata 'آمِينَ' (kabulkanlah) dan 'حَيَّ' (marilah) termasuk Isim Fi'il Amr.", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 0, "Benar! Keduanya adalah Isim Fi'il Amr yang sangat sering diucapkan dalam shalat dan adzan."),
            QuizQuestion("l17q4", "l17", "Susun seruan adzan berikut: 'Marilah menuju shalat!'", "", QuizType.ARRANGE_SENTENCE,
                listOf("حَيَّ", "عَلَى", "الصَّلَاةِ"), 0, "حَيَّ (Isim Fi'il Amr) + عَلَى (Huruf Jar) + الصَّلَاةِ (Isim Majrur).")
        )
    )

    // ==================== LEVEL MAHIR ====================
    private fun levelMahir(): Level = Level(
        id = "mahir",
        type = LevelType.MAHIR,
        title = "Mahir",
        titleAr = "الماهر",
        description = "Analisa kitab, i'rab kalimat panjang, studi Alfiyah Ibnu Malik, dan kaidah tingkat tinggi.",
        icon = "👑",
        lessons = listOf(
            lessonAnalisaKitabGundul(),
            lessonIrabLengkap(),
            lessonAlfiyah(),
            lessonTarkibTinggi(),
            lessonKaidahLanjutan()
        ),
        requiredLevel = "lanjutan"
    )

    private fun lessonAnalisaKitabGundul() = Lesson(
        id = "mh1",
        levelId = "mahir",
        title = "Analisa Kitab Gundul",
        titleAr = "تحليل الكتب بدون تشكيل",
        order = 1,
        summary = "Cara membaca dan menganalisa teks Arab tanpa harakat (kitab gundul) menggunakan kaidah Nahwu.",
        sections = listOf(
            LessonSection(
                title = "Strategi Membaca Kitab Gundul",
                content = "Kitab Gundul (tanpa harakat/syakal) adalah tantangan utama bagi pelajar bahasa Arab. Langkah-langkah menganalisa:\n\n1. Identifikasi jenis kata (Isim/Fi'il/Huruf)\n2. Cari Fi'il → tentukan Fa'il-nya\n3. Cari Mubtada → tentukan Khabar-nya\n4. Perhatikan huruf-huruf 'amil (إنّ، كان، dll)\n5. Perhatikan struktur Idhafah\n6. Beri harakat berdasarkan kedudukan\n\nTips:\n• Baca banyak teks bertasykal dulu\n• Hafal pola-pola kata (wazan)\n• Kenali kosa kata umum kitab kuning\n• Latihan secara bertahap dan konsisten"
            ),
            LessonSection(
                title = "Contoh Praktis",
                content = "Teks gundul: قال الامام الشافعي طلب العلم افضل من صلاة النافلة\n\nAnalisa:\nقال → Fi'il Madhi\nالامام → Fa'il (marfu')\nالشافعي → Badal/Na'at (marfu')\nطلب العلم → Mubtada (Idhafah, marfu')\nافضل → Khabar (marfu')\nمن صلاة → Jar Majrur (Idhafah)\nالنافلة → Mudhaf Ilaih (majrur)\n\nHasil: قَالَ الإِمَامُ الشَّافِعِيُّ: طَلَبُ العِلْمِ أَفْضَلُ مِنْ صَلَاةِ النَّافِلَةِ"
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "بسم الله الرحمن الرحيم",
                transliteration = "Bismillahir rahmanir rahim",
                translation = "Dengan nama Allah Yang Maha Pengasih lagi Maha Penyayang",
                analysis = "بِ = Huruf Jar. اسمِ = Isim majrur, mudhaf. اللهِ = Mudhaf ilaih, majrur. الرحمنِ = Na'at, majrur. الرحيمِ = Na'at kedua, majrur.",
                wordByWord = listOf(
                    WordAnalysis("بِـ", "dengan", "Huruf Jar", ""),
                    WordAnalysis("اسْمِ", "nama", "Isim Majrur + Mudhaf", "majrur bi kasrah"),
                    WordAnalysis("اللَّهِ", "Allah", "Mudhaf Ilaih", "majrur bi kasrah"),
                    WordAnalysis("الرَّحْمَنِ", "Maha Pengasih", "Na'at Pertama", "majrur bi kasrah"),
                    WordAnalysis("الرَّحِيمِ", "Maha Penyayang", "Na'at Kedua", "majrur bi kasrah")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("mh1q1", "mh1", "Langkah pertama membaca kitab gundul:", "", QuizType.MULTIPLE_CHOICE,
                listOf("Langsung memberi harakat", "Identifikasi jenis kata", "Mencari artinya", "Menghafal"), 1, "Langkah pertama adalah mengidentifikasi jenis kata (Isim/Fi'il/Huruf) dalam kalimat."),
            QuizQuestion("mh1q2", "mh1", "Dalam 'قال الامام' — kata 'الامام' berkedudukan:", "", QuizType.GUESS_IRAB,
                listOf("Maf'ul bih", "Fa'il", "Mubtada", "Khabar"), 1, "الإمامُ adalah Fa'il dari fi'il قال, sehingga marfu'."),
            QuizQuestion("mh1q3", "mh1", "Pernyataan: Saat membaca kitab gundul, langkah pertama sebelum memberi harakat adalah mengenali jenis kata dan kedudukannya dalam kalimat.", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 0, "Benar! Harakat akhir dalam bahasa Arab mengikuti kedudukan I'rab kata tersebut di dalam kalimat."),
            QuizQuestion("mh1q4", "mh1", "Susun kalimat kitab gundul berikut sesuai i'rabnya: 'Menuntut ilmu itu utama'", "", QuizType.ARRANGE_SENTENCE,
                listOf("طَلَبُ", "العِلْمِ", "أَفْضَلُ"), 0, "طَلَبُ (Mubtada + Mudhaf) + العِلْمِ (Mudhaf Ilaih majrur) + أَفْضَلُ (Khabar marfu').")
        )
    )

    private fun lessonIrabLengkap() = Lesson(
        id = "mh2",
        levelId = "mahir",
        title = "I'rab Kalimat Panjang",
        titleAr = "إعراب الجمل الطويلة",
        order = 2,
        summary = "Latihan menganalisa (i'rab) kalimat-kalimat panjang dan kompleks secara lengkap.",
        sections = listOf(
            LessonSection(
                title = "Metode I'rab Sistematis",
                content = "Untuk meng-i'rab kalimat panjang, gunakan metode berikut:\n\n1. Pecah kalimat menjadi unit-unit terkecil\n2. Tentukan jenis jumlah (Ismiyah/Fi'liyah)\n3. I'rab kata per kata dari awal:\n   a. Sebutkan jenis kata (Isim/Fi'il/Huruf)\n   b. Sebutkan kedudukan (Fa'il/Maf'ul/Mubtada/dll)\n   c. Sebutkan tanda i'rab + alasannya\n4. Perhatikan jumlah di dalam jumlah (Jumlah Hal, Jumlah Sifat, dll)\n5. Identifikasi posisi setiap jumlah tersebut"
            ),
            LessonSection(
                title = "Latihan I'rab",
                content = "إِنَّ الطَّالِبَ الَّذِي يَجْتَهِدُ فِي دُرُوسِهِ يَنْجَحُ فِي الامْتِحَانِ\n\nI'rab lengkap:\n• إنَّ: Huruf taukid wa nashab, mabni\n• الطالبَ: Isim Inna, manshub bi fathah\n• الذي: Isim Maushul, na'at dalam posisi nashab, mabni\n• يجتهدُ: Fi'il mudhari' marfu' bi dhammah (Shilah Maushul)\n• في: Huruf Jar\n• دروسِهِ: Isim majrur (mudhaf) + ه (mudhaf ilaih)\n• ينجحُ: Fi'il mudhari' marfu' — khabar Inna\n• في الامتحانِ: Jar Majrur muta'alliq bi ينجح"
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "كَانَ المُسْلِمُونَ الأَوَّلُونَ يُحِبُّونَ العِلْمَ حُبًّا شَدِيدًا",
                transliteration = "Kaanal muslimuunal awwaluuna yuhibbuunal 'ilma hubban syadiidan",
                translation = "Kaum Muslim pertama/terdahulu sangat mencintai ilmu",
                analysis = "كان: Fi'il naqish. المسلمون: Isim Kana, marfu' bi waw. الأولون: Na'at, marfu' bi waw. يحبون: Fi'il mudhari' (Khabar Kana jumlah fi'liyah). العلمَ: Maf'ul bih, manshub. حبّاً: Maf'ul muthlaq, manshub. شديداً: Na'at dari حبّاً, manshub.",
                wordByWord = listOf(
                    WordAnalysis("كَانَ", "adalah", "Fi'il Madhi Naqish", ""),
                    WordAnalysis("المُسْلِمُونَ", "kaum Muslim", "Isim Kana", "marfu' bi wawu"),
                    WordAnalysis("الأَوَّلُونَ", "terdahulu", "Na'at", "marfu' bi wawu"),
                    WordAnalysis("يُحِبُّونَ", "mencintai", "Fi'il Mudhari' (Khabar Kana)", "marfu' bi tsubutun nun"),
                    WordAnalysis("العِلْمَ", "ilmu", "Maf'ul Bih", "manshub bi fathah"),
                    WordAnalysis("حُبًّا", "kecintaan", "Maf'ul Muthlaq", "manshub bi fathah"),
                    WordAnalysis("شَدِيدًا", "yang sangat", "Na'at", "manshub bi fathah")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("mh2q1", "mh2", "Dalam 'إنَّ الطالبَ' — kata 'الطالب' kedudukannya:", "", QuizType.GUESS_IRAB,
                listOf("Fa'il", "Mubtada", "Isim Inna", "Khabar"), 2, "الطالبَ adalah Isim Inna, manshub bi fathah."),
            QuizQuestion("mh2q2", "mh2", "Khabar Kana bisa berupa...", "", QuizType.MULTIPLE_CHOICE,
                listOf("Hanya mufrad", "Hanya jumlah", "Mufrad, jumlah, atau syibhul jumlah", "Hanya huruf"),
                2, "Khabar Kana seperti khabar mubtada: bisa mufrad, jumlah fi'liyah, jumlah ismiyah, atau syibhul jumlah."),
            QuizQuestion("mh2q3", "mh2", "Dalam kalimat 'إِنَّ الطَّالِبَ الَّذِي يَجْتَهِدُ يَنْجَحُ', kata 'يَنْجَحُ' berposisi sebagai:", "إِنَّ الطَّالِبَ الَّذِي يَجْتَهِدُ يَنْجَحُ", QuizType.GUESS_IRAB,
                listOf("Shilah Maushul", "Khabar Inna (Jumlah Fi'liyah)", "Na'at", "Hal"),
                1, "يَجْتَهِدُ adalah Shilah Maushul, sedangkan يَنْجَحُ melengkapi makna إِنَّ الطَّالِبَ sehingga menjadi Khabar Inna."),
            QuizQuestion("mh2q4", "mh2", "Pernyataan: Dalam meng-i'rab kalimat panjang, kalimat di dalam Shilah Maushul tetap memiliki posisi i'rab sendiri di dalamnya.", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 0, "Benar! Setiap jumlah di dalam jumlah memiliki analisa internal serta kedudukan eksternal.")
        )
    )

    private fun lessonAlfiyah() = Lesson(
        id = "mh3",
        levelId = "mahir",
        title = "Studi Alfiyah Ibnu Malik",
        titleAr = "دراسة ألفية ابن مالك",
        order = 3,
        summary = "Pengantar Alfiyah Ibnu Malik — kitab nazham 1000 bait yang mencakup seluruh kaidah Nahwu dan Sharaf.",
        sections = listOf(
            LessonSection(
                title = "Tentang Alfiyah Ibnu Malik",
                content = "Alfiyah Ibnu Malik (ألفية ابن مالك) adalah masterpiece ilmu Nahwu dan Sharaf. Ditulis oleh Imam Muhammad bin Abdullah bin Malik At-Thai (600-672 H) dalam bentuk sya'ir (nazham) sebanyak 1002 bait.\n\nAlfiyah ini mencakup seluruh kaidah Nahwu dan Sharaf dalam bahasa Arab. Kitab ini menjadi rujukan utama di berbagai pesantren dan universitas Islam di seluruh dunia.\n\nBait pembuka:\n\nقَالَ مُحَمَّدٌ هُوَ ابْنُ مَالِكِ\nأَحْمَدُ رَبِّي اللهَ خَيْرَ مَالِكِ\n\nMuhammad berkata, dialah Ibnu Malik\nAku memuji Tuhanku, Allah sebaik-baik Pemilik"
            ),
            LessonSection(
                title = "Bait-bait Penting tentang Kalam",
                content = "كَلَامُنَا لَفْظٌ مُفِيدٌ كَاسْتَقِمْ\nوَاسْمٌ وَفِعْلٌ ثُمَّ حَرْفٌ الكَلِمْ\n\nArtinya:\n'Kalam kita adalah lafaz yang bermanfaat seperti \"Istaqim!\" (Tetaplah lurus!)\nDan Isim, Fi'il, kemudian Huruf — itulah Kalim'\n\nبِالجَرِّ وَالتَّنْوِينِ وَالنِّدَا وَأَلْ\nوَمُسْنَدًا لِلِاسْمِ تَمْيِيزٌ حَصَلْ\n\n'Dengan Jar, Tanwin, Nida', dan Al\nSerta dijadikan Musnad, pembeda Isim tercapai'\n\nBait ini merangkum tanda-tanda Isim yang telah kita pelajari!"
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "كَلَامُنَا لَفْظٌ مُفِيدٌ كَاسْتَقِمْ",
                transliteration = "Kalaamunaa lafzhun mufiidun ka-staqim",
                translation = "Kalam kita adalah lafaz yang bermanfaat seperti 'Istaqim'",
                analysis = "كلامُنا: Mubtada (marfu'), mudhaf ke نا. لفظٌ: Khabar (marfu'). مفيدٌ: Na'at (marfu'). كاستقم: Jar Majrur (كَ = huruf jar, استقم = contoh kalam).",
                wordByWord = listOf(
                    WordAnalysis("كَلَامُنَا", "kalam kami", "Mubtada + Mudhaf Ilaih", "marfu' bi dhammah"),
                    WordAnalysis("لَفْظٌ", "lafaz", "Khabar", "marfu' bi dhammah"),
                    WordAnalysis("مُفِيدٌ", "bermanfaat", "Na'at", "marfu' bi dhammah"),
                    WordAnalysis("كَاسْتَقِمْ", "seperti Istaqim", "Jar wa Majrur (Hikayah)", "")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("mh3q1", "mh3", "Alfiyah Ibnu Malik terdiri dari berapa bait?", "", QuizType.MULTIPLE_CHOICE,
                listOf("100 bait", "500 bait", "Sekitar 1000 bait", "2000 bait"), 2, "Alfiyah berasal dari kata 'alf' (seribu), terdiri dari 1002 bait."),
            QuizQuestion("mh3q2", "mh3", "Siapa penulis Alfiyah?", "", QuizType.MULTIPLE_CHOICE,
                listOf("Imam Sibawaih", "Ibnu Hisyam", "Ibnu Malik", "Al-Jurjani"), 2, "Penulisnya adalah Imam Muhammad bin Abdullah bin Malik At-Thai."),
            QuizQuestion("mh3q3", "mh3", "Pernyataan: Dalam bait Ibnu Malik 'كَلَامُنَا لَفْظٌ مُفِيدٌ كَاسْتَقِمْ', kata 'اِسْتَقِمْ' adalah contoh kalam berbentuk satu fi'il amr + fa'il mustatir.", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 0, "Benar! اِسْتَقِمْ mengandung Fi'il Amr dan Fa'il Mustatir (أَنْتَ), sehingga sudah membentuk Kalam yang sempurna."),
            QuizQuestion("mh3q4", "mh3", "Susun penggalan bait pembuka Kalam dalam Alfiyah Ibnu Malik:", "", QuizType.ARRANGE_SENTENCE,
                listOf("كَلَامُنَا", "لَفْظٌ", "مُفِيدٌ", "كَاسْتَقِمْ"), 0, "Bunyi bait Alfiyah: كَلَامُنَا لَفْظٌ مُفِيدٌ كَاسْتَقِمْ.")
        )
    )

    private fun lessonTarkibTinggi() = Lesson(
        id = "mh4",
        levelId = "mahir",
        title = "Tarkib Tingkat Tinggi",
        titleAr = "التراكيب المتقدمة",
        order = 4,
        summary = "Struktur kalimat kompleks: Ta'liq, Taqdim-Ta'khir, Hadzf, dan Taqdir.",
        sections = listOf(
            LessonSection(
                title = "Taqdim & Ta'khir (تقديم وتأخير)",
                content = "Mendahulukan atau mengakhirkan unsur kalimat dari posisi aslinya untuk tujuan balaghah atau kaidah tertentu.\n\nContoh: إِيَّاكَ نَعْبُدُ (Hanya kepada-Mu kami menyembah).\nMaf'ul bih (إِيَّاكَ) didahulukan sebelum fi'il untuk makna PEMBATASAN (Hasr).",
                highlight = "Taqdim al-Maf'ul berfungsi untuk pembatasan makna (Hasr)"
            ),
            LessonSection(
                title = "Hadzf (الحذف) & Taqdir (التقدير)",
                content = "1. Hadzf: Membuang unsur kalimat yang sudah jelas dari konteks.\n   Contoh: مَنْ فَعَلَ هَذَا؟ أَنَا (Taqdirnya: أَنَا فَعَلْتُ هَذَا — Fi'il & Maf'ul dibuang).\n\n2. Taqdir: Mengembalikan unsur yang dibuang secara analitis agar i'rabnya utuh.\n   Contoh: بِسْمِ اللهِ → Taqdirnya: أَبْتَدِئُ بِسْمِ اللهِ (Aku memulai dengan nama Allah)."
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "إِيَّاكَ نَعْبُدُ وَإِيَّاكَ نَسْتَعِينُ",
                transliteration = "Iyyaaka na'budu wa iyyaaka nasta'iin",
                translation = "Hanya kepada-Mu kami menyembah dan hanya kepada-Mu kami memohon pertolongan",
                analysis = "إياك: Maf'ul bih muqaddam (didahulukan) → untuk makna HASR (pembatasan). نعبد: Fi'il mudhari' + fa'il (نا = kami). و: Huruf Athaf. Struktur yang sama diulang untuk penekanan.",
                wordByWord = listOf(
                    WordAnalysis("إِيَّاكَ", "hanya kepada-Mu", "Dhamir Nashab (Maf'ul Bih Muqaddam)", "mabni fi mahalli nashbin"),
                    WordAnalysis("نَعْبُدُ", "kami menyembah", "Fi'il Mudhari' + Fa'il Mustatir", "marfu' bi dhammah"),
                    WordAnalysis("وَ", "dan", "Huruf Athaf", ""),
                    WordAnalysis("إِيَّاكَ", "hanya kepada-Mu", "Dhamir Nashab (Maf'ul Bih Muqaddam)", "mabni fi mahalli nashbin"),
                    WordAnalysis("نَسْتَعِينُ", "kami memohon pertolongan", "Fi'il Mudhari' + Fa'il Mustatir", "marfu' bi dhammah")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("mh4q1", "mh4", "Mendahulukan Maf'ul dari Fi'il biasanya untuk makna:", "", QuizType.MULTIPLE_CHOICE,
                listOf("Memperindah", "Pembatasan (Hasr)", "Kebiasaan saja", "Tidak ada tujuan"), 1, "Taqdim al-Maf'ul (mendahulukan objek) biasanya untuk tujuan Hasr (pembatasan / hanya itu saja)."),
            QuizQuestion("mh4q2", "mh4", "Apa itu Taqdir dalam Nahwu?", "", QuizType.MULTIPLE_CHOICE,
                listOf("Menambah kata baru", "Mengembalikan unsur yang dibuang (hadzf) secara analitis", "Mengubah makna", "Menerjemahkan"), 1, "Taqdir adalah mengembalikan unsur kalimat yang di-hadzf (dibuang) agar bisa dianalisa."),
            QuizQuestion("mh4q3", "mh4", "Dalam kalimat 'إِيَّاكَ نَعْبُدُ', apa kedudukan 'إِيَّاكَ'?", "إِيَّاكَ نَعْبُدُ", QuizType.GUESS_IRAB,
                listOf("Mubtada", "Fa'il", "Maf'ul Bih Muqaddam (Manshub)", "Khabar"),
                2, "إِيَّاكَ adalah Dhamir Nashab yang didahulukan sebagai Maf'ul Bih Muqaddam."),
            QuizQuestion("mh4q4", "mh4", "Pernyataan: Hadzf (penghapusan kata) diperbolehkan jika masih ada petunjuk konteks yang membuat maknanya tetap jelas.", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 0, "Benar! Kaidah Nahwu membolehkan Hadzf selama ada qarinah/petunjuk konteks.")
        )
    )

    private fun lessonKaidahLanjutan() = Lesson(
        id = "mh5",
        levelId = "mahir",
        title = "Kaidah-Kaidah Lanjutan",
        titleAr = "القواعد المتقدمة",
        order = 5,
        summary = "Kaidah-kaidah penting: Isim Ghairu Munsharif, Fi'il yang di-Mabni-kan, Ta'jub, Madh wa Dzam.",
        sections = listOf(
            LessonSection(
                title = "Isim Ghairu Munsharif",
                content = "Isim Ghairu Munsharif (الاسم غير المنصرف) = isim yang tidak menerima tanwin dan kasrah (dijarrkan dengan fathah).\n\nPenyebab (harus punya 2 illat atau 1 illat kuat):\n• Alamiyah (nama) + Ta'nits → فَاطِمَةُ\n• Alamiyah + 'Ujmah → إِبْرَاهِيمُ\n• Alamiyah + Ziyadah alif-nun → عُثْمَانُ\n• Shighat Muntahal Jumuk → مَسَاجِدُ\n• Shifat + Wazan af'al → أَحْمَرُ\n\nContoh jar: صَلَّيْتُ فِي مَسَاجِدَ كَثِيرَةٍ\n(مساجدَ dijarkan dengan fathah, bukan kasrah!)"
            ),
            LessonSection(
                title = "Uslub Ta'jub (Ungkapan Takjub)",
                content = "Ta'jub (التعجب) = ungkapan kekaguman/keheranan.\n\n2 Pola:\n1. مَا أَفْعَلَ + المفعول به\n   مَا أَجْمَلَ السَّمَاءَ! (Betapa indahnya langit!)\n\n2. أَفْعِلْ بِـ + الفاعل\n   أَجْمِلْ بِالسَّمَاءِ! (Betapa indahnya langit!)\n\nKeduanya bermakna sama, hanya struktur berbeda."
            ),
            LessonSection(
                title = "Ni'ma dan Bi'sa (Pujian dan Celaan)",
                content = "نِعْمَ (sebaik-baik) dan بِئْسَ (seburuk-buruk) digunakan untuk memuji dan mencela.\n\nPola: نِعْمَ/بِئْسَ + الفاعل + المخصوص\n\nContoh:\nنِعْمَ الرَّجُلُ أَبُو بَكْرٍ (Sebaik-baik lelaki adalah Abu Bakar)\nبِئْسَ الصِّفَةُ الكَذِبُ (Seburuk-buruk sifat adalah dusta)"
            )
        ),
        examples = listOf(
            LessonExample(
                arabic = "مَا أَعْظَمَ هَذَا الدِّينَ!",
                transliteration = "Maa a'zhama haadzad diina!",
                translation = "Betapa agungnya agama ini!",
                analysis = "ما: Ta'jubiyah (isim nakirah). أعظمَ: Fi'il ta'jub (fi'il madhi). هذا الدينَ: Maf'ul bih, manshub. Pola: ما أفعلَ + المفعول به.",
                wordByWord = listOf(
                    WordAnalysis("مَا", "betapa", "Ma Ta'jubiyah (Mubtada)", "mabni fi mahalli raf'in"),
                    WordAnalysis("أَعْظَمَ", "agungnya", "Fi'il Ta'jub (Madhi)", "mabni 'alal fath"),
                    WordAnalysis("هَذَا", "ini", "Isim Isyarah (Maf'ul Bih)", "mabni fi mahalli nashbin"),
                    WordAnalysis("الدِّينَ", "agama", "Badal dari هذا", "manshub bi fathah")
                )
            )
        ),
        quizQuestions = listOf(
            QuizQuestion("mh5q1", "mh5", "Isim Ghairu Munsharif dijarkan dengan:", "", QuizType.MULTIPLE_CHOICE,
                listOf("Kasrah", "Fathah (pengganti kasrah)", "Dhammah", "Sukun"), 1, "Isim Ghairu Munsharif dijarkan dengan Fathah sebagai pengganti Kasrah."),
            QuizQuestion("mh5q2", "mh5", "'ما أجملَ السماءَ!' adalah uslub:", "", QuizType.MULTIPLE_CHOICE,
                listOf("Nida'", "Istifham", "Ta'jub", "Nafi"), 2, "Pola مَا أَفْعَلَ adalah uslub Ta'jub (ungkapan kekaguman)."),
            QuizQuestion("mh5q3", "mh5", "Pernyataan: Kata 'نِعْمَ' digunakan untuk pujian, sedangkan 'بِئْسَ' digunakan untuk celaan.", "", QuizType.TRUE_FALSE,
                listOf("Benar", "Salah"), 0, "Benar! Keduanya adalah Fi'il Jamid untuk Madh (pujian) dan Dzam (celaan)."),
            QuizQuestion("mh5q4", "mh5", "Susun ungkapan Ta'jub: 'Betapa agungnya agama ini!'", "", QuizType.ARRANGE_SENTENCE,
                listOf("مَا", "أَعْظَمَ", "هَذَا", "الدِّينَ"), 0, "Pola Ta'jub: مَا أَعْظَمَ + Maf'ul Bih (هَذَا الدِّينَ).")
        )
    )
}
