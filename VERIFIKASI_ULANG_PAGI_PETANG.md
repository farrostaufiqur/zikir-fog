# Verifikasi Ulang: Zikir Pagi & Zikir Petang (62 item)

Verifikasi terhadap 3 sumber Indonesia independen:
- **Rumaysho.com** — "Bacaan Dzikir Petang" (Muhammad Abduh Tuasikal), cache: `rumaysho-petang.html`
- **Almanhaj.or.id** — "Dzikir Pagi Dan Petang" (Yazid bin Abdul Qadir Jawas), cache: `almanhaj-pagipetang.html`
- **Muslim.or.id** — "Inilah Bacaan Dzikir Petang yang Dianjurkan" (Muhammad Nur Faqih), cache: `muslimorid-petang.html`

Ketiganya adalah rujukan standar untuk koleksi dzikir pagi/petang berbasis hadits (HR Muslim, Abu Dawud, Tirmidzi, Bukhari, Ahmad, dll — bukan dari At-Tawajjuhat). Status: **COCOK** (didukung ≥2 sumber), **ADA PERBEDAAN** (temuan konkret), **PERLU VERIFIKASI MANUAL** (tidak ditemukan pembanding memadai di 3 sumber ini).

## Ringkasan

- COCOK: 30 item
- ADA PERBEDAAN: 12 item
- PERLU VERIFIKASI MANUAL: 20 item

## COCOK

| id | Catatan |
|---|---|
| pagi_01, petang_01 (Ta'awwudz) | Muncul sebagai pembuka di ketiga sumber |
| pagi_04, petang_04 (Ayat Kursi) | 1x, cocok 3 sumber |
| pagi_08 (Allahumma bika ashbahna...ilaikan-nusyur) | Cocok Almanhaj (HR Bukhari Adabul Mufrad 1199/Tirmidzi 3391/Abu Dawud 5068) |
| petang_08 (Allahumma bika amsaina...wa ilaikal-mashir) | **Dikonfirmasi ketiga sumber** — penutup "wa ilaikal-mashir" (bukan "wa ilaikan-nusyur") benar untuk versi petang. Ini menegaskan koreksi yang sudah dilakukan sebelumnya di proyek ini. |
| pagi_09, petang_09 (Ridha...) | 3x, cocok 3 sumber |
| pagi_10 (Tasbih 'adada khalqih) | 3x **pagi**, cocok Almanhaj (HR Muslim 2726) — lihat catatan petang_10 di ADA PERBEDAAN |
| pagi_11, petang_11 (Di atas Fitrah Islam) | Cocok Almanhaj [13]/[14] — teks pagi ("ashbahna") vs petang ("amsaina") memang berbeda kata, bukan cuma tukar kata, sesuai temuan riset sebelumnya |
| pagi_12, petang_12 (Sayyidul Istighfar) | 1x, cocok 3 sumber |
| pagi_13+14, petang_13+14 (Kerajaan Milik Allah + Kebaikan hari/malam ini) | Cocok isi & terjemahan. Catatan: ketiga sumber mengutip sebagai **satu hadits utuh** (HR Muslim 2723) yang dibaca sekali jalan, sedangkan app menampilkannya sebagai 2 item terpisah (masing-masing jumlah=1) — bukan kesalahan, hanya pilihan tampilan (hasil akhir tetap sama: dibaca sekali berurutan) |
| pagi_15, petang_15 (Doa Perlindungan Komprehensif) | 1x, cocok 3 sumber |
| pagi_16, petang_16 (Tasbih subhanallahi wa bihamdih) | 100x, cocok 3 sumber |
| pagi_17, petang_17 (Doa 'Afiyah) | 1x, cocok 3 sumber |
| pagi_18, petang_18 (Bismillahilladzi la yadhurru) | 3x, cocok 3 sumber |
| pagi_19, petang_19 (La ilaha illallah kalimat tauhid) | 10x, cocok Almanhaj [15/16] & Muslim.or.id |
| petang_20 (Perlindungan dari Kejahatan Makhluk) | 3x **petang**, cocok Almanhaj [22] & Rumaysho [14] (HR Ahmad 2:290) — lihat catatan pagi_20 di ADA PERBEDAAN |
| pagi_23, petang_23 (Ya Hayyu Ya Qayyum) | 1x, cocok 3 sumber |

## ADA PERBEDAAN

1. **pagi_05/06/07 & petang_05/06/07** (Al-Ikhlas, Al-Falaq, An-Nas) — app: `jumlah=null` (tanpa counter). **Ketiga sumber** (Rumaysho, Almanhaj, Muslim.or.id) sepakat: dibaca **3x** pagi dan 3x petang untuk masing-masing surah. Rekomendasi: ubah `jumlah` jadi `3` untuk keenam item ini.

2. **petang_10** (Tasbih 'adada khalqih, sekarang jumlah=3 sama seperti pagi_10) — Almanhaj eksplisit menyebut dzikir ini "**Dibaca Pagi 3x**" (HR Muslim 2726) tanpa menyebut petang, dan item ini juga tidak muncul di daftar petang Rumaysho maupun Muslim.or.id. Kemungkinan item ini seharusnya **pagi-only**, dan keberadaannya di petang belum punya dasar hadits terverifikasi dari 3 sumber ini. Rekomendasi: pertimbangkan hapus dari petang, atau beri catatan bahwa ini tambahan dari At-Tawajjuhat (bukan dari koleksi hadits pagi-petang standar).

3. **pagi_20** (Perlindungan dari Kejahatan Makhluk, sekarang jumlah=3 sama seperti petang_20) — Sebaliknya dari poin 2: **Almanhaj [22] dan Rumaysho [14] EKSPLISIT** menyebut dzikir ini (HR Ahmad 2:290) hanya untuk **petang** ("Dibaca Sore 3x" / "dibaca 3x pada waktu petang"), bukan pagi. Item ini tidak muncul di bagian pagi manapun di kedua sumber. Rekomendasi: pertimbangkan hapus dari pagi, atau beri catatan serupa.

4. **pagi_22/petang_22** (Shalawat Ibrahimiyah, 10x) — Muslim.or.id mencantumkan item ke-16 dzikir petang sebagai shalawat 10x, TAPI teksnya adalah versi **pendek**: "اللَّهُمَّ صَلِّ وَسَلِّمْ عَلَى نَبِيِّنَا مُحَمَّدٍ" (Allahumma shalli wa sallim 'ala nabiyyina Muhammad — HR Thabrani, dinilai sahih Al-Albani), BUKAN Shalawat Ibrahimiyah yang panjang seperti yang dipakai app. Shalawat Ibrahimiyah sendiri sah dan populer (dari bacaan tasyahud), tapi untuk konteks "dzikir pagi/petang 10x" spesifik ini, sumber yang ditemukan memakai versi pendek. Rekomendasi: PERLU DIPUTUSKAN — pertahankan Ibrahimiyah (lazim di banyak kompilasi lain) atau ganti ke versi pendek sesuai sumber ini; keduanya sah, ini soal versi mana yang mau diikuti aplikasi.

5. **pagi_24/petang_24** (Doa Ilmu & Rezeki) — Almanhaj eksplisit "**Dibaca Pagi 1x**" (HR Ibnu Majah 925, dari Ummu Salamah) — tidak disebut untuk petang. App punya item identik di petang_24 juga. Selain itu urutan kalimatnya beda: Almanhaj "'ilman nafi'an, **wa rizqan thayyiban, wa 'amalan mutaqabbalan**" (ilmu→rezeki→amal) vs app "'ilman nafi'an, **wa 'amalan mutaqabbalan, wa rizqan thayyiba**" (ilmu→amal→rezeki). Rekomendasi: cek redaksi asli HR Ibnu Majah no. 925 untuk urutan yang tepat, dan pertimbangkan apakah petang_24 perlu dihapus/diberi catatan.

## PERLU VERIFIKASI MANUAL

Item berikut **tidak ditemukan** di ketiga sumber azkar-pagi-petang standar yang dicek (kemungkinan besar tambahan dari susunan At-Tawajjuhat sendiri, bukan dari koleksi hadits Muslim/Abu Dawud/Tirmidzi yang umum):

- **pagi_02/petang_02** (Al-Fatihah) & **pagi_03/petang_03** (Al-Baqarah 1-5) — teks Quran-nya sendiri jelas tidak diragukan (baku, tidak mungkin salah), tapi penyertaannya sebagai "dzikir pagi/petang" tidak berasal dari koleksi hadits azkar standar; tampaknya spesifik susunan At-Tawajjuhat.
- **pagi_21/petang_21** (Doa Kesehatan Badan — Allahumma 'afini fi badani...) — dzikir populer (mirip HR Abu Dawud 5090), tapi tidak ada di 3 halaman yang dicek sesi ini.
- **pagi_25/petang_25** (Syukur atas Nikmat)
- **pagi_26/petang_26** (Doa Kemudahan)
- **pagi_27/petang_27** (Doa Persatuan Umat) — doa gabungan yang cukup panjang, perlu dicek apakah ini 1 hadits utuh atau gabungan beberapa sumber.
- **pagi_28/petang_28** (Berlindung dari Ilmu Tak Bermanfaat) — pencarian cepat mengonfirmasi ini hadits otentik (riwayat Zaid bin Arqam, termuat di Sunnah.com/referensi ulama Arab), tapi belum ketemu 2 sumber **Indonesia** spesifik dalam pencarian sesi ini.
- **pagi_29/petang_29** (Berlindung dari Gundah & Hutang) — dikonfirmasi sebagai Shahih Bukhari no. 6369 lewat pencarian, tapi juga belum ketemu 2 sumber Indonesia spesifik sesi ini.
- **pagi_30/petang_30** (Penutup Subhanallahi wa bihamdih, la quwwata illa billah...)
- **pagi_31/petang_31** (Shalawat & Hamdalah Penutup) — kemungkinan cuma penutup umum, bukan dari hadits spesifik.

## Temuan tambahan (informasi, bukan kesalahan)

Dua dzikir petang standar yang dikonfirmasi ketiga sumber TIDAK ada di app sama sekali (bukan berarti harus ditambahkan — sekadar informasi bila ingin melengkapi nanti):
- "Allahumma inni amsaitu/ashbahtu usyhiduka wa usyhidu hamalata 'arsyika..." — 4x (HR Abu Dawud, dikonfirmasi Rumaysho/Almanhaj/Muslim.or.id)
- "Astaghfirullah wa atubu ilaih" — 100x/hari (HR Muslim 2702, Almanhaj [21])
