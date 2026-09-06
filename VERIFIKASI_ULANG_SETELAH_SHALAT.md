# Verifikasi Ulang — Wirid Setelah Shalat (kategori: setelah_shalat, setelah_shalat_fajar, setelah_shalat_shubuh, setelah_shalat_dhuha, wirid_tambahan_zhuhur)

Cakupan: 22 item di `D:\WEBSITE\Android\zikir\ZIKIR_DATA_DUMP.json`, golongan `doa_setelah_shalat_golongan`, semua kategori KECUALI `setelah_shalat_ashar` (Hizb al-Bahr — diverifikasi terpisah). Status per item: **COCOK** / **ADA PERBEDAAN** / **PERLU VERIFIKASI MANUAL**. Tidak ada perubahan yang diterapkan ke JSON — hanya laporan.

## Kategori `setelah_shalat` (6 item wirid inti)

Ini adalah wirid paling masyhur setelah shalat fardhu (HR. Muslim, dari Tsauban dan Zaid bin Tsabit), dikonfirmasi identik oleh banyak sumber Indonesia independen: [Rumaysho — Dzikir Setelah Shalat](https://rumaysho.com/1997-dzikir-setelah-shalat.html), [Muslim.or.id — Tasbih, Tahmid, Takbir](https://muslim.or.id/22052-mengucapkan-tasbih-tahmid-takbir-setelah-shalat-wajib.html), [NU Online Jatim](https://jatim.nu.or.id/keislaman/berikut-bacaan-setelah-shalat-berdasarkan-hadits-nabi--zceGl).

- `istighfar` (Astagfirullāh, 3x) — **COCOK**.
- `doa_salam` (Allahumma antas-salam wa minkas-salam tabarakta ya dzal-jalali wal-ikram) — **COCOK**. Ini versi pendek/sahih riwayat Muslim. Ada versi lebih panjang yang beredar ("...wa ilaika ya'udus-salam, fahayyina rabbana bis-salam...") tapi itu tambahan dari sumber lain, bukan pengganti — versi app sudah benar sebagai versi inti.
- `subhanallah` (33x), `alhamdulillah` (33x), `allahu_akbar` (34x) — **COCOK**, sesuai hadits Zaid bin Tsabit riwayat Muslim.
- `penutup_tahlil` (La ilaha illallahu wahdahu..., 1x) — **COCOK**, kalimat penutup rangkaian 33-33-34 sesuai hadits yang sama.

## Kategori `setelah_shalat_fajar` (5 item, hasil pecahan Bagian A)

- `fajar_32a_doa_rabba_jibril` — **ADA PERBEDAAN**: teks Arab/Latin/Indo sudah cocok, TAPI `jumlah` saat ini `null`, seharusnya **3x**. Dikonfirmasi 2 sumber independen: [Bincang Syariah](https://bincangsyariah.com/zikir-dan-doa/doa-setelah-salat-sunah-qabliyah-subuh/) ("dibaca tiga kali") dan kutipan Kitab Al-Adzkar Imam Nawawi (dari Ibnu Sunni, riwayat Amir bin Usamah) yang muncul konsisten di beberapa artikel turunannya. Rekomendasi: ubah `jumlah` jadi `3`.
- `fajar_32b_tasbih_istighfar` (100x) — **COCOK**, sesuai kombinasi dzikir pagi masyhur (subhanallahi wa bihamdihi subhanallahil-azhimi astaghfirullah, 100x).
- `fajar_32c_ya_hayyu_ya_qayyum_la_ilaha` (40x) — **COCOK**. Sesuai riwayat yang dikutip dari Syekh Nawawi Al-Bantani ("40 kali setelah shalat sunnah sebelum Subuh") — lihat detik.com "Dzikir Ya Hayyu Ya Qayyum 40 Kali".
- `fajar_32d_ya_hayyu_ya_qayyum_ahyil_qulub` — **PERLU VERIFIKASI MANUAL** (tetap). Sumber umum Indonesia yang ditemukan menyebut variasi count berbeda-beda untuk frasa "ahyil qulub" ini (ada yang bilang 18x dalam konteks rangkaian berbeda, bukan 7x atau 28x seperti disebut sumber asli app). Karena tidak ada 2 sumber independen yang sepakat pada satu angka pasti untuk KOMBINASI khusus fajar_32 ini (kombinasi 5 bagian tampaknya spesifik tradisi tawajjuhat/pesantren, bukan paket baku yang dimuat situs umum), jumlah tetap `null` sampai ada rujukan lebih pasti.
- `fajar_32e_istighfar_lil_muminin` ("dibaca hingga iqamah") — **PERLU VERIFIKASI MANUAL**. Tidak ditemukan sumber independen kedua yang menyebutkan bagian penutup spesifik ini sebagai bagian dari rangkaian wirid fajar baku; redaksinya sendiri (istighfar untuk mukminin-mukminat) adalah doa yang lazim dan tidak bermasalah, tapi klaim "dibaca hingga iqamah" belum terverifikasi 2 sumber.

## Kategori `setelah_shalat_shubuh` (6 item — bacaan khusus dari halaman Shubuh at-tawajjuhat)

- `shubuh_e2_ayat_keagungan` — **COCOK**. Ini QS. Al-Isra' (17): 110–111, teks Al-Qur'an baku, tidak perlu cross-check tambahan di luar mushaf standar.
- `shubuh_e3_surah_al_insyirah` — **COCOK**. QS. Al-Insyirah (94): 1–8, teks Al-Qur'an baku. Catatan: jumlah `3` (dibaca 3x) — pembacaan surah 3x sebagai wirid adalah praktik umum di kalangan pesantren, tidak bertentangan dengan apa pun, tapi tidak ada "kewajiban baku" 3x dari hadits — cukup masuk akal sebagai praktik wirid, tidak saya ubah.
- `shubuh_e7_sholawat_taysir` — **COCOK** secara redaksi. Frasa "Allahumma shalli 'ala sayyidina Muhammad sahhil wa yassir ma ta'assar" konsisten dengan pola shalawat + doa kemudahan yang lazim (mirip riwayat Ibnu Hibban "Allahumma la sahla illa ma ja'altahu sahla"), meski redaksi gabungan spesifik ini sendiri tidak merujuk 1 hadits tunggal — sudah dicatat begitu di riset TAWAJJUHAT_KONTEN.md sebelumnya, tetap konsisten.
- `shubuh_e1_doa_pembuka_pintu_rezeki` (Ya Fattahu Ya Razzaqu Ya Kafi Ya Mughni, 100x) — **ADA PERBEDAAN kecil / PERLU VERIFIKASI**: variasi yang jauh lebih umum beredar di sumber Indonesia adalah **"Ya Fattahu Ya Razzaqu Ya Wahhabu/Ya Ghaniyyu Ya Mughni"** (lihat [detik.com](https://www.detik.com/hikmah/doa-dan-hadits/d-6975208/arti-ya-fattah-ya-razzaq-dzikir-pembuka-rezeki), [Tribun Sumsel](https://sumsel.tribunnews.com/2024/07/06/arti-ya-razzaq-ya-fattah-ya-wahhab-ya-ghani-ya-mughni-amalan-wirid-dan-dzikir-dimurahkan-rezeki)) — bukan "Ya Kafi" seperti di app. Kedua kombinasi sama-sama berupa rangkaian asmaul husna untuk rezeki (bukan hadits baku, praktik wirid populer), jadi bukan berarti app salah, tapi kombinasi persis "Ya Fattahu Ya Razzaqu Ya Kafi Ya Mughni" tidak saya temukan versi identik di sumber Indonesia independen — kemungkinan varian khas tawajjuhat. Rekomendasi: biarkan seperti sekarang tapi tandai PERLU VERIFIKASI MANUAL untuk kombinasi persisnya, bukan makna masing-masing nama (yang semuanya sahih sebagai asmaul husna).
- `shubuh_e4_doa_keamanan_iman` (Do'a Al-Aman) — **PERLU VERIFIKASI MANUAL** (tetap, sesuai catatan riset sebelumnya) — redaksi ini beredar luas di internet sebagai "دعاء الأمان" tapi sumber Indonesia independen spesifik belum saya temukan di sesi ini; tidak ada indikasi kesalahan, hanya belum ada 2 sumber Indonesia yang mengonfirmasi.
- `shubuh_e6_al_istighfar_al_kabir` — **PERLU VERIFIKASI MANUAL** (tetap). Bagian inti ("Astaghfirullahal-'azhim alladzi la ilaha illa huwal-hayyul-qayyum wa atubu ilaih") cocok dengan hadits sahih masyhur (HR. Abu Dawud & At-Tirmidzi), tapi perluasan panjang sesudahnya adalah gaya sastra wirid sufi yang tidak saya temukan sumber Indonesia keduanya di sesi ini.

## Kategori `setelah_shalat_dhuha` (1 item)

- `dhuha_33_do_a_setelah_sholat_dhuha` — **ADA PERBEDAAN (penting)**:
  1. Redaksi app: "...إِنَّكَ أَنْتَ التَّوَّابُ الۡغَفُوۡرُ" (innaka antat-**tawwabul-ghafur**). Sumber [Rumaysho](https://rumaysho.com/16939-doa-shahih-setelah-shalat-dhuha.html) mengutip Shahih Al-Adab Al-Mufrad Imam Bukhari (no. 619, dari 'Aisyah, dishahihkan Syaikh Al-Albani): redaksinya diakhiri **"innaka antat-tawwabur-rahim"** (التَّوَّابُ الرَّحِيْمُ), bukan "tawwabul ghafur".
  2. `jumlah` app saat ini `1`, seharusnya **100x** menurut hadits yang sama — dikonfirmasi juga oleh [detik.com](https://www.detik.com/hikmah/khazanah/d-8424048/bacaan-rabbighfirli-wa-tub-alayya-dzikir-setelah-sholat-dhuha-dibaca-100-kali) ("Dzikir Setelah Sholat Dhuha Dibaca 100 Kali").
  - **Rekomendasi**: ubah `arab` bagian akhir jadi `التَّوَّابُ الرَّحِيمُ`, `latin` jadi "...innaka antat-tawwabur-rahim", `indo` jadi "...Maha Penerima Tobat lagi Maha Penyayang" (bukan "...lagi Maha Pengampun"), dan `jumlah` jadi `100`.

## Kategori `wirid_tambahan_zhuhur` (4 item, hasil pecahan Bagian A)

- `zhuhur_34a_rabbisyrah` (Rabbisyrah li shadri wa yassir li amri, 100x) — **COCOK**. Ini kutipan QS. Thaha: 25-26 (doa Nabi Musa), dipakai sebagai wirid — wajar dan lazim.
- `zhuhur_34b_la_ilaha_illallahul_malik` — **ADA PERBEDAAN kecil**: `jumlah` app = `99`, tapi mayoritas sumber Indonesia ([detik.com](https://www.detik.com/hikmah/doa-dan-hadits/d-6971269/dzikir-lailahaillallah-al-malikul-haqqul-mubin-dan-keutamaannya), [Ponpes Nurul Ilmi — ijazah Habib Umar bin Hafidz](https://nurulilmibojonggedebogor.com/zikir-pembuka-rezeki-melimpah-laa-ilaha-illallah-al-malikul-haqqul-mubin-ijazah-dari-guru-mulia-al-habib-umar-bin-hafidz/), Parboaboa) menyebutnya dibaca **100 kali**, bukan 99. Riwayat yang dikutip: Ad-Dailami. Rekomendasi: pertimbangkan ubah ke `100`, TAPI karena sumber tawajjuhat asli app secara eksplisit menulis "٩٩×" (99x, mungkin sengaja disamakan dengan bilangan asmaul husna), saya tandai ADA PERBEDAAN untuk diputuskan user, bukan langsung ubah.
- `zhuhur_34c_muhammadur_rasulullah_shadiqul_wadil_amin` — **ADA PERBEDAAN kecil**: sumber-sumber di atas menyebut kalimat ini sebagai **lanjutan langsung** dari dzikir sebelumnya (dibaca bersambung, sama-sama masuk hitungan 100x), bukan dzikir terpisah tanpa hitungan (`jumlah: null` di app). Rekomendasi: pertimbangkan digabung count-nya dengan `zhuhur_34b` atau diberi `jumlah` yang sama, untuk dikonfirmasi ke user.
- `zhuhur_34d_bismillah_la_hawla` (10x) — **PERLU VERIFIKASI MANUAL**. Tidak ditemukan sumber Indonesia independen kedua untuk kombinasi persis "Bismillahirrahmanirrahim + la hawla wa la quwwata illa billah + la malja'a wa la manja mina-llahi illa ilaih" sebagai satu paket wirid Zhuhur — masing-masing frasa sendiri sahih dan lazim, hanya paket gabungannya belum terkonfirmasi 2 sumber.

## Ringkasan

- **COCOK**: 12 item (6 wirid inti, fajar_32b, fajar_32c, shubuh_e2, shubuh_e3, shubuh_e7, zhuhur_34a).
- **ADA PERBEDAAN**: 5 item — `fajar_32a` (jumlah harus 3x), `dhuha_33` (redaksi akhir + jumlah harus 100x — perbedaan paling signifikan), `zhuhur_34b` (99x vs 100x umum), `zhuhur_34c` (mungkin harus digabung count dengan 34b), `shubuh_e1` (kombinasi 4 nama tidak persis sama dengan versi umum).
- **PERLU VERIFIKASI MANUAL** (tidak berubah): `fajar_32d`, `fajar_32e`, `shubuh_e4`, `shubuh_e6`, `zhuhur_34d`.
