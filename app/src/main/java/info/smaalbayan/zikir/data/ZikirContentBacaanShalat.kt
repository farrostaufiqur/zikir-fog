package info.smaalbayan.zikir.data

/**
 * Rangkaian bacaan di dalam gerakan sholat, Takbiratul Ihram s.d. Salam - lihat
 * DRAF_BACAAN_SHALAT.md untuk sumber tiap item.
 */
internal val rangkaianBacaanShalatItems: List<ZikirItem> = listOf(
        ZikirItem(
            id = "shalat_01_takbiratul_ihram",
            judul = "Takbiratul Ihram",
            arab = "اللَّهُ أَكْبَرُ",
            latin = "Allahu Akbar.",
            indo = "Allah Mahabesar. (diucapkan sambil mengangkat kedua tangan, mengawali sholat)",
            jumlah = null,
        ),
        ZikirItem(
            id = "shalat_02_doa_iftitah",
            judul = "Do'a Iftitah (riwayat Abu Hurairah)",
            arab = "اللَّهُمَّ بَاعِدْ بَيْنِي وَبَيْنَ خَطَايَايَ كَمَا بَاعَدْتَ بَيْنَ الْمَشْرِقِ وَالْمَغْرِبِ، اللَّهُمَّ نَقِّنِي مِنْ خَطَايَايَ كَمَا يُنَقَّى الثَّوْبُ الْأَبْيَضُ مِنَ الدَّنَسِ، اللَّهُمَّ اغْسِلْنِي مِنْ خَطَايَايَ بِالثَّلْجِ وَالْمَاءِ وَالْبَرَدِ",
            latin = "Allahumma ba'id baini wa baina khathayaya kama ba'adta bainal-masyriqi wal-maghrib. Allahumma naqqini min khathayaya kama yunaqqats-tsaubul-abyadhu minad-danas. Allahummaghsilni min khathayaya bits-tsalji wal-ma'i wal-barad.",
            indo = "Ya Allah, jauhkanlah antara aku dan kesalahan-kesalahanku sebagaimana Engkau menjauhkan antara timur dan barat. Ya Allah, sucikanlah aku dari kesalahan-kesalahanku sebagaimana kain putih disucikan dari kotoran. Ya Allah, bersihkanlah aku dari kesalahan-kesalahanku dengan salju, air, dan embun beku.",
            jumlah = null,
        ),
        ZikirItem(
            id = "shalat_03_taawwudz",
            judul = "Ta'awwudz",
            arab = "أَعُوْذُ بِاللَّهِ مِنَ الشَّيْطَانِ الرَّجِيْمِ",
            latin = "A'udzu billahi minasy-syaithanir-rajim",
            indo = "Aku berlindung kepada Allah dari godaan setan yang terkutuk.",
            jumlah = null,
        ),
        ZikirItem(
            id = "shalat_04_al_fatihah",
            judul = "Al-Fatihah",
            arab = "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ ﴿١﴾ الْحَمْدُ لِلَّهِ رَبِّ الْعَالَمِينَ ﴿٢﴾ الرَّحْمَٰنِ الرَّحِيمِ ﴿٣﴾ مَالِكِ يَوْمِ الدِّينِ ﴿٤﴾ إِيَّاكَ نَعْبُدُ وَإِيَّاكَ نَسْتَعِينُ ﴿٥﴾ اهْدِنَا الصِّرَاطَ الْمُسْتَقِيمَ ﴿٦﴾ صِرَاطَ الَّذِينَ أَنْعَمْتَ عَلَيْهِمْ غَيْرِ الْمَغْضُوبِ عَلَيْهِمْ وَلَا الضَّالِّينَ ﴿٧﴾",
            latin = "Bismillahir-rahmanir-rahim. Al-hamdu lillahi rabbil-'alamin. Ar-rahmanir-rahim. Maliki yaumid-din. Iyyaka na'budu wa iyyaka nasta'in. Ihdinash-shiratal-mustaqim. Shiratal-ladzina an'amta 'alaihim ghairil-maghdhubi 'alaihim wa ladh-dhallin.",
            indo = "Dengan nama Allah Yang Maha Pengasih lagi Maha Penyayang. Segala puji bagi Allah, Tuhan semesta alam. Yang Maha Pengasih lagi Maha Penyayang. Pemilik hari pembalasan. Hanya kepada-Mu kami menyembah dan hanya kepada-Mu kami mohon pertolongan. Tunjukilah kami jalan yang lurus. (Yaitu) jalan orang-orang yang telah Engkau beri nikmat, bukan jalan mereka yang dimurkai dan bukan pula jalan mereka yang sesat.",
            jumlah = 1,
        ),
        ZikirItem(
            id = "shalat_05_takbir_ruku",
            judul = "Takbir Turun Ruku'",
            arab = "اللَّهُ أَكْبَرُ",
            latin = "Allahu Akbar.",
            indo = "Allah Mahabesar. (sambil turun ke posisi ruku')",
            jumlah = null,
        ),
        ZikirItem(
            id = "shalat_06_doa_ruku",
            judul = "Do'a Ruku'",
            arab = "سُبْحَانَ رَبِّيَ الْعَظِيمِ وَبِحَمْدِهِ",
            latin = "Subhana rabbiyal 'azhimi wa bihamdih.",
            indo = "Mahasuci Tuhanku Yang Mahaagung, dan aku memuji-Nya.",
            jumlah = 3,
        ),
        ZikirItem(
            id = "shalat_07a_itidal_samiallahu",
            judul = "I'tidal: Sami'allahu Liman Hamidah",
            arab = "سَمِعَ اللَّهُ لِمَنْ حَمِدَهُ",
            latin = "Sami'allahu liman hamidah.",
            indo = "Allah mendengar orang yang memuji-Nya. (diucapkan sambil bangkit dari ruku')",
            jumlah = null,
        ),
        ZikirItem(
            id = "shalat_07b_itidal_rabbana",
            judul = "I'tidal: Rabbana wa Lakal Hamd",
            arab = "رَبَّنَا وَلَكَ الْحَمْدُ مِلْءَ السَّمَاوَاتِ وَمِلْءَ الْأَرْضِ وَمِلْءَ مَا شِئْتَ مِنْ شَيْءٍ بَعْدُ",
            latin = "Rabbana wa lakal-hamdu mil'as-samawati wa mil'al-ardhi wa mil'a ma syi'ta min syai'im ba'du.",
            indo = "Ya Tuhan kami, bagi-Mu segala puji, sepenuh langit dan sepenuh bumi, dan sepenuh apa yang Engkau kehendaki setelah itu. (diucapkan setelah berdiri tegak/i'tidal sempurna)",
            jumlah = null,
        ),
        ZikirItem(
            id = "shalat_08_takbir_sujud",
            judul = "Takbir Turun Sujud",
            arab = "اللَّهُ أَكْبَرُ",
            latin = "Allahu Akbar.",
            indo = "Allah Mahabesar. (sambil turun sujud)",
            jumlah = null,
        ),
        ZikirItem(
            id = "shalat_09_doa_sujud",
            judul = "Do'a Sujud",
            arab = "سُبْحَانَ رَبِّيَ الْأَعْلَى وَبِحَمْدِهِ",
            latin = "Subhana rabbiyal a'la wa bihamdih.",
            indo = "Mahasuci Tuhanku Yang Mahatinggi, dan aku memuji-Nya.",
            jumlah = 3,
        ),
        ZikirItem(
            id = "shalat_10_duduk_antara_sujud",
            judul = "Duduk Antara Dua Sujud",
            arab = "رَبِّ اغْفِرْ لِي وَارْحَمْنِي وَاجْبُرْنِي وَارْفَعْنِي وَارْزُقْنِي وَاهْدِنِي وَعَافِنِي وَاعْفُ عَنِّي",
            latin = "Rabbighfirli, warhamni, wajburni, warfa'ni, warzuqni, wahdini, wa'afini, wa'fu 'anni.",
            indo = "Ya Tuhanku, ampunilah aku, sayangilah aku, cukupilah (tutuplah) kekuranganku, angkatlah derajatku, berilah aku rezeki, berilah aku petunjuk, sehatkanlah aku, dan maafkanlah aku.",
            jumlah = null,
        ),
        ZikirItem(
            id = "shalat_11_sujud_kedua",
            judul = "Sujud Kedua",
            arab = "سُبْحَانَ رَبِّيَ الْأَعْلَى وَبِحَمْدِهِ",
            latin = "Subhana rabbiyal a'la wa bihamdih.",
            indo = "Mahasuci Tuhanku Yang Mahatinggi, dan aku memuji-Nya.",
            jumlah = 3,
        ),
        ZikirItem(
            id = "shalat_12_tasyahud_awal",
            judul = "Tasyahud Awal (riwayat Ibnu Abbas)",
            arab = "التَّحِيَّاتُ الْمُبَارَكَاتُ الصَّلَوَاتُ الطَّيِّبَاتُ لِلَّهِ، السَّلَامُ عَلَيْكَ أَيُّهَا النَّبِيُّ وَرَحْمَةُ اللَّهِ وَبَرَكَاتُهُ، السَّلَامُ عَلَيْنَا وَعَلَى عِبَادِ اللَّهِ الصَّالِحِينَ، أَشْهَدُ أَنْ لَا إِلَهَ إِلَّا اللَّهُ وَأَشْهَدُ أَنَّ مُحَمَّدًا رَسُولُ اللَّهِ",
            latin = "Attahiyyatul mubarakatush-shalawatuth-thayyibatu lillah, assalamu 'alaika ayyuhan-nabiyyu wa rahmatullahi wa barakatuh, assalamu 'alaina wa 'ala 'ibadillahish-shalihin, asyhadu alla ilaha illallah wa asyhadu anna Muhammadar-rasulullah.",
            indo = "Segala penghormatan, keberkahan, rahmat, dan kebaikan adalah milik Allah. Semoga kesejahteraan, rahmat, dan berkah Allah tercurah kepadamu wahai Nabi. Semoga kesejahteraan tercurah kepada kami dan kepada hamba-hamba Allah yang saleh. Aku bersaksi tiada Tuhan selain Allah, dan aku bersaksi bahwa Muhammad adalah utusan Allah.",
            jumlah = null,
        ),
        ZikirItem(
            id = "shalat_13_tasyahud_akhir",
            judul = "Tasyahud Akhir (riwayat Ibnu Abbas) & Shalawat Ibrahimiyah",
            arab = "التَّحِيَّاتُ الْمُبَارَكَاتُ الصَّلَوَاتُ الطَّيِّبَاتُ لِلَّهِ، السَّلَامُ عَلَيْكَ أَيُّهَا النَّبِيُّ وَرَحْمَةُ اللَّهِ وَبَرَكَاتُهُ، السَّلَامُ عَلَيْنَا وَعَلَى عِبَادِ اللَّهِ الصَّالِحِينَ، أَشْهَدُ أَنْ لَا إِلَهَ إِلَّا اللَّهُ وَأَشْهَدُ أَنَّ مُحَمَّدًا رَسُولُ اللَّهِ اللَّهُمَّ صَلِّ عَلَى مُحَمَّدٍ وَعَلَى آلِ مُحَمَّدٍ كَمَا صَلَّيْتَ عَلَى إِبْرَاهِيمَ وَعَلَى آلِ إِبْرَاهِيمَ إِنَّكَ حَمِيدٌ مَجِيدٌ",
            latin = "Attahiyyatul mubarakatush-shalawatuth-thayyibatu lillah, assalamu 'alaika ayyuhan-nabiyyu wa rahmatullahi wa barakatuh, assalamu 'alaina wa 'ala 'ibadillahish-shalihin, asyhadu alla ilaha illallah wa asyhadu anna Muhammadar-rasulullah. Allahumma shalli 'ala Muhammad wa 'ala ali Muhammad kama shallaita 'ala Ibrahim wa 'ala ali Ibrahim innaka hamidum majid.",
            indo = "Segala penghormatan, keberkahan, rahmat, dan kebaikan adalah milik Allah. Semoga kesejahteraan, rahmat, dan berkah Allah tercurah kepadamu wahai Nabi. Semoga kesejahteraan tercurah kepada kami dan kepada hamba-hamba Allah yang saleh. Aku bersaksi tiada Tuhan selain Allah, dan aku bersaksi bahwa Muhammad adalah utusan Allah. Kemudian membaca Shalawat Ibrahimiyah: Ya Allah, limpahkanlah shalawat kepada Muhammad dan keluarga Muhammad, sebagaimana Engkau telah melimpahkan shalawat kepada Ibrahim dan keluarga Ibrahim. Sesungguhnya Engkau Maha Terpuji lagi Maha Mulia.",
            jumlah = null,
        ),
        ZikirItem(
            id = "shalat_14_doa_sebelum_salam",
            judul = "Do'a Berlindung dari 4 Perkara",
            arab = "اللَّهُمَّ إِنِّي أَعُوذُ بِكَ مِنْ عَذَابِ جَهَنَّمَ، وَمِنْ عَذَابِ الْقَبْرِ، وَمِنْ فِتْنَةِ الْمَحْيَا وَالْمَمَاتِ، وَمِنْ شَرِّ فِتْنَةِ الْمَسِيحِ الدَّجَّالِ",
            latin = "Allahumma inni a'udzu bika min 'adzabi jahannam, wa min 'adzabil-qabri, wa min fitnatil-mahya wal-mamati, wa min syarri fitnatil-masihid-dajjal.",
            indo = "Ya Allah, sesungguhnya aku berlindung kepada-Mu dari azab Jahannam, dari azab kubur, dari fitnah kehidupan dan kematian, dan dari keburukan fitnah Al-Masih Dajjal.",
            jumlah = null,
        ),
        ZikirItem(
            id = "shalat_15_salam",
            judul = "Salam",
            arab = "السَّلَامُ عَلَيْكُمْ وَرَحْمَةُ اللَّهِ",
            latin = "Assalamu 'alaikum wa rahmatullah.",
            indo = "Semoga keselamatan dan rahmat Allah tercurah atas kalian. (diucapkan 2x: menoleh ke kanan, lalu ke kiri, menutup sholat)",
            jumlah = null,
        ),
)

/**
 * Variasi/tambahan bacaan sholat (Qunut Subuh, varian Tasyahud) - opsional, bukan
 * pengganti rangkaian utama.
 */
internal val variasiTambahanShalatItems: List<ZikirItem> = listOf(
        ZikirItem(
            id = "shalat_v1_qunut_subuh",
            judul = "Qunut Subuh",
            arab = "اللَّهُمَّ اهْدِنِي فِيمَنْ هَدَيْتَ، وَعَافِنِي فِيمَنْ عَافَيْتَ، وَتَوَلَّنِي فِيمَنْ تَوَلَّيْتَ، وَبَارِكْ لِي فِيمَا أَعْطَيْتَ، وَقِنِي شَرَّ مَا قَضَيْتَ، فَإِنَّكَ تَقْضِي وَلَا يُقْضَى عَلَيْكَ، وَإِنَّهُ لَا يَذِلُّ مَنْ وَالَيْتَ، وَلَا يَعِزُّ مَنْ عَادَيْتَ، تَبَارَكْتَ رَبَّنَا وَتَعَالَيْتَ، فَلَكَ الْحَمْدُ عَلَى مَا قَضَيْتَ، أَسْتَغْفِرُكَ وَأَتُوبُ إِلَيْكَ، وَصَلَّى اللَّهُ عَلَى سَيِّدِنَا مُحَمَّدٍ النَّبِيِّ الْأُمِّيِّ وَعَلَى آلِهِ وَصَحْبِهِ وَسَلَّمَ",
            latin = "Allahummahdini fiman hadait, wa 'afini fiman 'afait, wa tawallani fiman tawallait, wa barik li fima a'thait, wa qini syarra ma qadhait, fa innaka taqdhi wa la yuqdha 'alaik, wa innahu la yazillu man walait, wa la ya'izzu man 'adait, tabarakta rabbana wa ta'alait, fa lakal hamdu 'ala ma qadhait, wa astaghfiruka wa atubu ilaik, wa shallallahu 'ala sayyidina Muhammadin nabiyyil ummiyyi wa 'ala alihi wa shahbihi wa sallam.",
            indo = "Ya Allah, tunjukilah aku sebagaimana orang yang telah Engkau tunjuki. Selamatkanlah aku sebagaimana orang yang telah Engkau selamatkan. Peliharalah aku sebagaimana orang yang telah Engkau pelihara. Berkahilah untukku apa yang telah Engkau berikan. Peliharalah aku dari keburukan yang telah Engkau tetapkan. Sesungguhnya Engkaulah yang menetapkan dan tidak ada yang menetapkan atas-Mu. Sesungguhnya tidak akan hina orang yang Engkau berikan wala (pertolongan/perwalian), dan tidak akan mulia orang yang Engkau musuhi. Mahaberkah Engkau, wahai Tuhan kami, dan Mahatinggi Engkau. Maka bagi-Mu segala puji atas apa yang telah Engkau tetapkan. Aku memohon ampun dan bertobat kepada-Mu. Semoga Allah melimpahkan shalawat kepada junjungan kami Muhammad, Nabi yang ummi, beserta keluarga dan sahabatnya.",
            jumlah = 1,
        ),
        ZikirItem(
            id = "shalat_v2_tasyahud_ibnu_masud",
            judul = "Tasyahud — Varian riwayat Ibnu Mas'ud",
            arab = "التَّحِيَّاتُ لِلَّهِ وَالصَّلَوَاتُ وَالطَّيِّبَاتُ، السَّلَامُ عَلَيْكَ أَيُّهَا النَّبِيُّ وَرَحْمَةُ اللَّهِ وَبَرَكَاتُهُ، السَّلَامُ عَلَيْنَا وَعَلَى عِبَادِ اللَّهِ الصَّالِحِينَ، أَشْهَدُ أَنْ لَا إِلَهَ إِلَّا اللَّهُ وَأَشْهَدُ أَنَّ مُحَمَّدًا عَبْدُهُ وَرَسُولُهُ",
            latin = "Attahiyyatu lillahi wash-shalawatu wath-thayyibat, assalamu 'alaika ayyuhan-nabiyyu wa rahmatullahi wa barakatuh, assalamu 'alaina wa 'ala 'ibadillahish-shalihin, asyhadu alla ilaha illallah wa asyhadu anna Muhammadan 'abduhu wa rasuluh.",
            indo = "Segala penghormatan bagi Allah, juga shalawat dan segala kebaikan. Semoga kesejahteraan, rahmat, dan berkah Allah tercurah kepadamu wahai Nabi. Semoga kesejahteraan tercurah kepada kami dan kepada hamba-hamba Allah yang saleh. Aku bersaksi tiada Tuhan selain Allah, dan aku bersaksi bahwa Muhammad adalah hamba dan utusan-Nya.",
            jumlah = null,
        ),
)
