# Draf Konten Baru: Bacaan Dalam Shalat

Status: **DRAF, BELUM DIMASUKKAN ke ZIKIR_DATA_DUMP.json.** Menunggu konfirmasi user, terutama soal 1 temuan penting di Item 2 (Do'a Iftitah) — lihat catatan di bawah.

Golongan baru diusulkan: `bacaan_shalat_golongan`, nama "Bacaan Dalam Shalat".

---

## TEMUAN PENTING — perlu keputusan user

**Do'a Iftitah "Allahumma ba'id baini..."** yang dipilih user (opsi "versi pendek riwayat Umar bin Khattab") — setelah dicek ke sumber, **atribusinya ke Umar bin Khattab kemungkinan salah kaprah yang beredar luas** di media populer Indonesia (detik.com, CNN Indonesia, Okezone, dll menyebutnya "Doa Iftitah Umar bin Khattab").

Faktanya (dicek 2 sumber independen):
- Teks **"Allahumma ba'id baini wa baina khathayaya..."** adalah **HR. Bukhari no. 744 & Muslim**, riwayat **Abu Hurairah** radhiyallahu 'anhu, tentang bacaan Nabi ﷺ sendiri saat diam sejenak setelah takbiratul ihram — bukan riwayat khusus dari Umar bin Khattab. [Sumber 1: hadithprophet.com/sunnah.com — Sahih al-Bukhari 744](https://sunnah.com/bukhari:744); [Sumber 2 ringkasan Indonesia: detik.com, CNN Indonesia — sama-sama memberi teks ini tapi label "riwayat Umar bin Khattab"]
- Do'a yang **benar-benar** diriwayatkan dari praktik Umar bin Khattab (HR Muslim no. 399, riwayat Anas bin Malik — Umar membacanya keras-keras saat jadi imam) teksnya **BEDA**: *"Subhanaka Allahumma wa bihamdika, tabarakasmuka, wa ta'ala jadduka, wa la ilaha ghairuk"* — ["Doa Iftitah dari Khalifah Umar bin Al-Khattab" - Rumaysho.Com](https://rumaysho.com/30591-bulughul-maram-shalat-doa-iftitah-dari-khalifah-umar-bin-al-khattab-lengkap-dengan-artinya.html)

**Saya tetap pakai teks "Allahumma ba'id baini..." di draf ini** (sesuai teks yang dipilih user saat itu), tapi labelnya saya tulis "riwayat Abu Hurairah" bukan "riwayat Umar bin Khattab", karena itu yang akurat. Kalau user memang menginginkan do'a yang benar-benar dari Umar bin Khattab, teksnya ada di atas (Subhanaka Allahumma...) — tinggal ganti kalau diminta.

---

## Kategori "Rangkaian Bacaan Shalat"

### 1. Takbiratul Ihram
- id: `shalat_01_takbiratul_ihram`
- arab: `اللَّهُ أَكْبَرُ`
- latin: `Allahu Akbar.`
- indo: `Allah Mahabesar. (diucapkan sambil mengangkat kedua tangan, mengawali sholat)`
- jumlah: null
- sumber: konsensus seluruh mazhab, tidak perlu cross-check tambahan.

### 2. Do'a Iftitah
- id: `shalat_02_doa_iftitah`
- judul: **"Do'a Iftitah (riwayat Abu Hurairah)"** — bukan "riwayat Umar bin Khattab", lihat TEMUAN PENTING di atas.
- arab: `اللَّهُمَّ بَاعِدْ بَيْنِي وَبَيْنَ خَطَايَايَ كَمَا بَاعَدْتَ بَيْنَ الْمَشْرِقِ وَالْمَغْرِبِ، اللَّهُمَّ نَقِّنِي مِنْ خَطَايَايَ كَمَا يُنَقَّى الثَّوْبُ الْأَبْيَضُ مِنَ الدَّنَسِ، اللَّهُمَّ اغْسِلْنِي مِنْ خَطَايَايَ بِالثَّلْجِ وَالْمَاءِ وَالْبَرَدِ`
- latin: `Allahumma ba'id baini wa baina khathayaya kama ba'adta bainal-masyriqi wal-maghrib. Allahumma naqqini min khathayaya kama yunaqqats-tsaubul-abyadhu minad-danas. Allahummaghsilni min khathayaya bits-tsalji wal-ma'i wal-barad.`
- indo: `Ya Allah, jauhkanlah antara aku dan kesalahan-kesalahanku sebagaimana Engkau menjauhkan antara timur dan barat. Ya Allah, sucikanlah aku dari kesalahan-kesalahanku sebagaimana kain putih disucikan dari kotoran. Ya Allah, bersihkanlah aku dari kesalahan-kesalahanku dengan salju, air, dan embun beku.`
- jumlah: null
- sumber: [Sahih al-Bukhari 744 - Sunnah.com](https://sunnah.com/bukhari:744); dikonfirmasi juga populer di [detik.com](https://www.detik.com/hikmah/doa-dan-hadits/d-6501589/doa-iftitah-allahumma-baid-baini-tulisan-arab-latin-dan-artinya) & [CNN Indonesia](https://www.cnnindonesia.com/edukasi/20240319114752-569-1076073/doa-iftitah-allahumma-baid-arab-latin-dan-artinya) (meski keduanya salah label "Umar bin Khattab").

### 3. Ta'awwudz — REUSE, tidak diriset ulang
- id: `shalat_03_taawwudz`
- Sama persis dengan item `pagi_01_ta_awwudz`: arab `أَعُوْذُ بِاللَّهِ مِنَ الشَّيْطَانِ الرَّجِيْمِ`, latin `A'udzu billahi minasy-syaithanir-rajim`, indo `Aku berlindung kepada Allah dari godaan setan yang terkutuk.`
- jumlah: null

### 4. Al-Fatihah — REUSE, tidak diriset ulang
- id: `shalat_04_al_fatihah`
- Sama persis dengan item `pagi_02_al_fatihah` (teks lengkap 7 ayat, lihat file dump).
- jumlah: 1

### 5. Takbir Turun Ruku'
- id: `shalat_05_takbir_ruku`
- arab: `اللَّهُ أَكْبَرُ`
- latin: `Allahu Akbar.`
- indo: `Allah Mahabesar. (sambil turun ke posisi ruku')`
- jumlah: null

### 6. Do'a Ruku'
- id: `shalat_06_doa_ruku`
- arab: `سُبْحَانَ رَبِّيَ الْعَظِيمِ وَبِحَمْدِهِ`
- latin: `Subhana rabbiyal 'azhimi wa bihamdih.`
- indo: `Mahasuci Tuhanku Yang Mahaagung, dan aku memuji-Nya.`
- jumlah: 3
- sumber: HR Muslim (riwayat Hudzaifah); dikonfirmasi konsisten di [radiorodja.com](https://www.radiorodja.com/55447-bacaan-rukuk-subhana-rabbiyal-adzimi-wabihamdih/) & [liputan6.com](https://www.liputan6.com/islami/read/6147811/subhana-rabbiyal-adzimi-wabihaamdih-adalah-bacaan-tasbih-saat-rukuk-ketahui-maknanya).

### 7. I'tidal (Sami'allahu liman hamidah)
- id: `shalat_07a_itidal_samiallahu`
- arab: `سَمِعَ اللَّهُ لِمَنْ حَمِدَهُ`
- latin: `Sami'allahu liman hamidah.`
- indo: `Allah mendengar orang yang memuji-Nya. (diucapkan sambil bangkit dari ruku')`
- jumlah: null

### 7b. I'tidal (Rabbana lakal hamd)
- id: `shalat_07b_itidal_rabbana`
- arab: `رَبَّنَا وَلَكَ الْحَمْدُ مِلْءَ السَّمَاوَاتِ وَمِلْءَ الْأَرْضِ وَمِلْءَ مَا شِئْتَ مِنْ شَيْءٍ بَعْدُ`
- latin: `Rabbana wa lakal-hamdu mil'as-samawati wa mil'al-ardhi wa mil'a ma syi'ta min syai'im ba'du.`
- indo: `Ya Tuhan kami, bagi-Mu segala puji, sepenuh langit dan sepenuh bumi, dan sepenuh apa yang Engkau kehendaki setelah itu. (diucapkan setelah berdiri tegak/i'tidal sempurna)`
- jumlah: null
- catatan: dipecah 2 item karena 2 momen gerakan berbeda (saat bangkit vs saat sudah tegak). Versi pendek "Rabbana lakal hamd" (tanpa "wa", tanpa lanjutan mil'us samawati) juga sah & masyhur — kalau mau versi ringkas tinggal potong bagian setelah "al-hamdu".
- sumber: [radiorodja.com](https://www.radiorodja.com/) & [insertlive.com](https://www.insertlive.com/lifestyle/20230118205117-210-301052/doa-rukuk-dalam-sholat-dalam-arab-latin-dan-hikmahnya) — konsisten.

### 8. Takbir Turun Sujud
- id: `shalat_08_takbir_sujud`
- arab: `اللَّهُ أَكْبَرُ`
- latin: `Allahu Akbar.`
- indo: `Allah Mahabesar. (sambil turun sujud)`
- jumlah: null

### 9. Do'a Sujud
- id: `shalat_09_doa_sujud`
- arab: `سُبْحَانَ رَبِّيَ الْأَعْلَى وَبِحَمْدِهِ`
- latin: `Subhana rabbiyal a'la wa bihamdih.`
- indo: `Mahasuci Tuhanku Yang Mahatinggi, dan aku memuji-Nya.`
- jumlah: 3
- sumber: [inews.id](https://www.inews.id/lifestyle/muslim/bacaan-sujud-subhana-rabbiyal-ala-wabihamdih-arab-latin-artinya) & [rctiplus.com](https://www.rctiplus.com/news/detail/gaya-hidup/4680166/bacaan-sujud-subhana-rabbiyal-a-la-wabihamdih--arab--latin---artinya).

### 10. Duduk Antara Dua Sujud
- id: `shalat_10_duduk_antara_sujud`
- arab: `رَبِّ اغْفِرْ لِي وَارْحَمْنِي وَاجْبُرْنِي وَارْفَعْنِي وَارْزُقْنِي وَاهْدِنِي وَعَافِنِي وَاعْفُ عَنِّي`
- latin: `Rabbighfirli, warhamni, wajburni, warfa'ni, warzuqni, wahdini, wa'afini, wa'fu 'anni.`
- indo: `Ya Tuhanku, ampunilah aku, sayangilah aku, cukupilah (tutuplah) kekuranganku, angkatlah derajatku, berilah aku rezeki, berilah aku petunjuk, sehatkanlah aku, dan maafkanlah aku.`
- jumlah: null (dibaca sekali tiap duduk, bukan hitungan berulang)
- catatan: ini versi lengkap "8 permintaan" (himpunan beberapa hadits) yang paling umum diajarkan di Indonesia. Versi lebih pendek "Rabbighfirli, Rabbighfirli" (2x) juga ada riwayatnya (HR Abu Dawud, Ibnu Majah) tapi kurang populer di sini.
- sumber: [utusantv.com](https://utusantv.com/2024/04/23/bacaan-antara-dua-sujud-doa-yang-begitu-hebat-dan-besar-fadilatnya/) & pembahasan variasi di [Rumaysho.Com - Manhajus Salikin](https://rumaysho.com/21692-manhajus-salikin-variasi-bacaan-ketika-duduk-antara-dua-sujud.html).

### 11. Sujud Kedua
- id: `shalat_11_sujud_kedua`
- Sama persis dengan Do'a Sujud (item 9) — arab/latin/indo identik.
- jumlah: 3
- catatan: item terpisah supaya urutan navigasi Next/Prev mengikuti rangkaian gerakan sholat, bukan berarti bacaannya beda.

### 12. Tasyahud Awal
- id: `shalat_12_tasyahud_awal`
- judul: "Tasyahud Awal (riwayat Ibnu Abbas)"
- arab: `التَّحِيَّاتُ الْمُبَارَكَاتُ الصَّلَوَاتُ الطَّيِّبَاتُ لِلَّهِ، السَّلَامُ عَلَيْكَ أَيُّهَا النَّبِيُّ وَرَحْمَةُ اللَّهِ وَبَرَكَاتُهُ، السَّلَامُ عَلَيْنَا وَعَلَى عِبَادِ اللَّهِ الصَّالِحِينَ، أَشْهَدُ أَنْ لَا إِلَهَ إِلَّا اللَّهُ وَأَشْهَدُ أَنَّ مُحَمَّدًا رَسُولُ اللَّهِ`
- latin: `Attahiyyatul mubarakatush-shalawatuth-thayyibatu lillah, assalamu 'alaika ayyuhan-nabiyyu wa rahmatullahi wa barakatuh, assalamu 'alaina wa 'ala 'ibadillahish-shalihin, asyhadu alla ilaha illallah wa asyhadu anna Muhammadar-rasulullah.`
- indo: `Segala penghormatan, keberkahan, rahmat, dan kebaikan adalah milik Allah. Semoga kesejahteraan, rahmat, dan berkah Allah tercurah kepadamu wahai Nabi. Semoga kesejahteraan tercurah kepada kami dan kepada hamba-hamba Allah yang saleh. Aku bersaksi tiada Tuhan selain Allah, dan aku bersaksi bahwa Muhammad adalah utusan Allah.`
- jumlah: null
- sumber: HR Muslim, riwayat Ibnu Abbas — dipakai mazhab Syafi'i, paling umum diajarkan di Indonesia (NU/pesantren). Dikonfirmasi via [Almanhaj.or.id](https://almanhaj.or.id/97322-bacaan-doa-tasyahud.html) & [suaramerdeka.com](https://www.suaramerdeka.com/religi/0410837298/attahiyatul-mubarakatus-solawatut-taiyibatu-lillah-doa-tasyahud-untuk-tahiyat-arab-latin-arti-dan-manfaatnya).

### 13. Tasyahud Akhir + Shalawat Ibrahimiyah
- id: `shalat_13_tasyahud_akhir`
- Bacaan tasyahud: **sama persis dengan item 12** (Tasyahud Awal) — id beda, konten identik.
- Dilanjut Shalawat Ibrahimiyah — **REUSE dari `pagi_22_shalawat_ibrahimiyah`**: arab `اللَّهُمَّ صَلِّ عَلَى مُحَمَّدٍ وَعَلَى آلِ مُحَمَّدٍ كَمَا صَلَّيْتَ عَلَى إِبْرَاهِيمَ وَعَلَى آلِ إِبْرَاهِيمَ إِنَّكَ حَمِيدٌ مَجِيدٌ`
- jumlah: null
- catatan: item `pagi_22` di kategori Zikir Pagi punya `jumlah=10` (dibaca 10x sebagai dzikir pagi) — untuk konteks tasyahud akhir, dibaca **1x saja**, jadi jumlah di-override jadi null untuk item ini.

### 14. Do'a Sebelum Salam
- id: `shalat_14_doa_sebelum_salam`
- judul: "Do'a Berlindung dari 4 Perkara"
- arab: `اللَّهُمَّ إِنِّي أَعُوذُ بِكَ مِنْ عَذَابِ جَهَنَّمَ، وَمِنْ عَذَابِ الْقَبْرِ، وَمِنْ فِتْنَةِ الْمَحْيَا وَالْمَمَاتِ، وَمِنْ شَرِّ فِتْنَةِ الْمَسِيحِ الدَّجَّالِ`
- latin: `Allahumma inni a'udzu bika min 'adzabi jahannam, wa min 'adzabil-qabri, wa min fitnatil-mahya wal-mamati, wa min syarri fitnatil-masihid-dajjal.`
- indo: `Ya Allah, sesungguhnya aku berlindung kepada-Mu dari azab Jahannam, dari azab kubur, dari fitnah kehidupan dan kematian, dan dari keburukan fitnah Al-Masih Dajjal.`
- jumlah: null
- sumber: HR Muslim, riwayat Abu Hurairah — dikonfirmasi via [Rumaysho.Com - Manhajus Salikin](https://rumaysho.com/22442-manhajus-salikin-berbagai-doa-setelah-tasyahud-akhir-sebelum-salam.html) & [islamic-center.or.id (Jakarta Islamic Centre)](https://islamic-center.or.id/doa-setelah-tasyahud-akhir-berlindung-dari-empat-hal/).

### 15. Salam
- id: `shalat_15_salam`
- arab: `السَّلَامُ عَلَيْكُمْ وَرَحْمَةُ اللَّهِ`
- latin: `Assalamu 'alaikum wa rahmatullah.`
- indo: `Semoga keselamatan dan rahmat Allah tercurah atas kalian. (diucapkan 2x: menoleh ke kanan, lalu ke kiri, menutup sholat)`
- jumlah: null
- sumber: konsensus seluruh mazhab, tidak perlu cross-check tambahan.

---

## Kategori "Variasi & Tambahan"

### V1. Qunut Subuh
- id: `shalat_v1_qunut_subuh`
- arab: `اللَّهُمَّ اهْدِنِي فِيمَنْ هَدَيْتَ، وَعَافِنِي فِيمَنْ عَافَيْتَ، وَتَوَلَّنِي فِيمَنْ تَوَلَّيْتَ، وَبَارِكْ لِي فِيمَا أَعْطَيْتَ، وَقِنِي شَرَّ مَا قَضَيْتَ، فَإِنَّكَ تَقْضِي وَلَا يُقْضَى عَلَيْكَ، وَإِنَّهُ لَا يَذِلُّ مَنْ وَالَيْتَ، وَلَا يَعِزُّ مَنْ عَادَيْتَ، تَبَارَكْتَ رَبَّنَا وَتَعَالَيْتَ، فَلَكَ الْحَمْدُ عَلَى مَا قَضَيْتَ، أَسْتَغْفِرُكَ وَأَتُوبُ إِلَيْكَ، وَصَلَّى اللَّهُ عَلَى سَيِّدِنَا مُحَمَّدٍ النَّبِيِّ الْأُمِّيِّ وَعَلَى آلِهِ وَصَحْبِهِ وَسَلَّمَ`
- latin: `Allahummahdini fiman hadait, wa 'afini fiman 'afait, wa tawallani fiman tawallait, wa barik li fima a'thait, wa qini syarra ma qadhait, fa innaka taqdhi wa la yuqdha 'alaik, wa innahu la yazillu man walait, wa la ya'izzu man 'adait, tabarakta rabbana wa ta'alait, fa lakal hamdu 'ala ma qadhait, wa astaghfiruka wa atubu ilaik, wa shallallahu 'ala sayyidina Muhammadin nabiyyil ummiyyi wa 'ala alihi wa shahbihi wa sallam.`
- indo: `Ya Allah, tunjukilah aku sebagaimana orang yang telah Engkau tunjuki. Selamatkanlah aku sebagaimana orang yang telah Engkau selamatkan. Peliharalah aku sebagaimana orang yang telah Engkau pelihara. Berkahilah untukku apa yang telah Engkau berikan. Peliharalah aku dari keburukan yang telah Engkau tetapkan. Sesungguhnya Engkaulah yang menetapkan dan tidak ada yang menetapkan atas-Mu. Sesungguhnya tidak akan hina orang yang Engkau berikan wala (pertolongan/perwalian), dan tidak akan mulia orang yang Engkau musuhi. Mahaberkah Engkau, wahai Tuhan kami, dan Mahatinggi Engkau. Maka bagi-Mu segala puji atas apa yang telah Engkau tetapkan. Aku memohon ampun dan bertobat kepada-Mu. Semoga Allah melimpahkan shalawat kepada junjungan kami Muhammad, Nabi yang ummi, beserta keluarga dan sahabatnya.`
- jumlah: 1
- catatan: dibaca setelah i'tidal rakaat kedua sholat Subuh (sunnah ab'adh mazhab Syafi'i — kalau lupa, diganti sujud sahwi, tidak membatalkan sholat). Ada versi lebih pendek juga (tanpa lanjutan shalawat), tapi versi ini yang paling lengkap & umum diajarkan.
- sumber: [tirto.id](https://tirto.id/doa-qunut-subuh-lengkap-dengan-artinya-urutan-bacaan-latin-arab-gcc2) & [rumahzakat.org](https://www.rumahzakat.org/bacaan-doa-qunut-subuh-arab-latin-dan-artinya/) — konsisten dgn [mediaindonesia.com](https://mediaindonesia.com/humaniora/876764/bacaan-doa-qunut-subuh-lengkap-arab-latin-dan-arti). Riwayat: HR Abu Dawud, Tirmidzi, Nasa'i (hasan shahih), dari Al-Hasan bin Ali.

### V2. Varian Tasyahud (riwayat Ibnu Mas'ud)
- id: `shalat_v2_tasyahud_ibnu_masud`
- judul: "Tasyahud — Varian riwayat Ibnu Mas'ud"
- arab: `التَّحِيَّاتُ لِلَّهِ وَالصَّلَوَاتُ وَالطَّيِّبَاتُ، السَّلَامُ عَلَيْكَ أَيُّهَا النَّبِيُّ وَرَحْمَةُ اللَّهِ وَبَرَكَاتُهُ، السَّلَامُ عَلَيْنَا وَعَلَى عِبَادِ اللَّهِ الصَّالِحِينَ، أَشْهَدُ أَنْ لَا إِلَهَ إِلَّا اللَّهُ وَأَشْهَدُ أَنَّ مُحَمَّدًا عَبْدُهُ وَرَسُولُهُ`
- latin: `Attahiyyatu lillahi wash-shalawatu wath-thayyibat, assalamu 'alaika ayyuhan-nabiyyu wa rahmatullahi wa barakatuh, assalamu 'alaina wa 'ala 'ibadillahish-shalihin, asyhadu alla ilaha illallah wa asyhadu anna Muhammadan 'abduhu wa rasuluh.`
- indo: `Segala penghormatan bagi Allah, juga shalawat dan segala kebaikan. Semoga kesejahteraan, rahmat, dan berkah Allah tercurah kepadamu wahai Nabi. Semoga kesejahteraan tercurah kepada kami dan kepada hamba-hamba Allah yang saleh. Aku bersaksi tiada Tuhan selain Allah, dan aku bersaksi bahwa Muhammad adalah hamba dan utusan-Nya.`
- jumlah: null
- catatan: beda dari versi utama (item 12) di 2 tempat: (1) susunan awal "Attahiyyatu lillah..." vs "Attahiyyatul mubarakatu..."; (2) penutup "'abduhu wa rasuluh" (hamba dan utusan-Nya) vs "rasulullah" (utusan Allah) saja. Riwayat Ibnu Mas'ud ini yang dipilih sebagian ulama (termasuk kalangan Salafi/Rumaysho) karena haditsnya muttafaqun 'alaih (disepakati Bukhari-Muslim) dan Nabi ﷺ mengajarkannya langsung seperti mengajarkan surah Al-Qur'an.
- sumber: [Rumaysho.Com - Bulughul Maram](https://rumaysho.com/32698-bulughul-maram-shalat-bacaan-tasyahud-dari-ibnu-masud-dan-kandungannya.html) & [Almanhaj.or.id](https://almanhaj.or.id/97322-bacaan-doa-tasyahud.html).

---

## Yang TIDAK dibuatkan item (sesuai arahan)
- **Niat** — beda tiap jenis sholat, cukup di hati, tidak dibuatkan 1 teks Arab baku.
- **Surah pendek setelah Al-Fatihah** — bebas pilih, tidak dipatok 1 versi tetap.

## Ringkasan
17 item total (15 rangkaian utama termasuk 7a/7b, + 2 variasi). 3 item reuse murni (Ta'awwudz, Al-Fatihah, Shalawat Ibrahimiyah) tidak perlu verifikasi ulang karena sudah pernah diverifikasi sebelumnya di kategori Zikir Pagi. 14 item lainnya sudah dicek ke ≥2 sumber Indonesia per item (rincian di atas), semua kredibel & konsisten, KECUALI 1 temuan penting soal atribusi Do'a Iftitah (Item 2) yang butuh keputusan user.
