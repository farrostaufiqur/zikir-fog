# Verifikasi Ulang: Hizb al-Bahr (22 segmen)

Sumber yang dipakai:
1. **ahmadalfajri.com** — "Teks Bacaan Hizib Bahr Paling Lengkap" (cache: `hizbbahr-alfajri.html`)
2. **fiqihmuslim.com** — "Teks Bacaan Hizib Bahr dan Terjemahannya" (cache: `hizbbahr-fiqihmuslim.html`)
3. **salawat.com** — "Hizbul Bahr" (dicek via WebFetch, tambahan untuk 2 temuan yang butuh sumber ke-3)

**Catatan penting:** cache `hizbbahr-nu.html` (jabar.nu.or.id) TIDAK berisi teks lengkap hizib — artikel itu hanya membahas sejarah/penyusun/tata cara dan mengarahkan ke "Download PDF" terpisah, jadi tidak bisa dipakai untuk cross-check redaksi.

**Catatan kedua (penting):** terjemahan Indonesia di ahmadalfajri.com dan fiqihmuslim.com **identik kata demi kata**, termasuk memakai ejaan gaya Malaysia ("kerana", "mahupun", "nescaya", "beristirehat") — jadi keduanya kemungkinan besar menyalin dari sumber Melayu yang sama, bukan dua terjemahan independen. Untuk teks ARAB keduanya tetap berguna sebagai pembanding karena redaksinya konsisten satu sama lain, tapi untuk soal "2 sumber independen" pada terjemahan, saya tambahkan salawat.com sebagai penyeimbang.

## Temuan Utama (perlu perhatian)

### 1. SEGMEN HILANG — "A'udzu bikalimatillahit-tammati" (PALING SIGNIFIKAN)
Tiga sumber (alfajri, fiqihmuslim, salawat.com) semuanya memuat kalimat:

**أَعُوذُ بِكَلِمَاتِ اللَّهِ التَّامَّاتِ مِنْ شَرِّ مَا خَلَقَ** — "Aku berlindung dengan kalimat-kalimat Allah yang sempurna dari kejahatan apa yang Dia ciptakan"

Posisinya: setelah segmen "بِسْمِ اللهِ الَّذِي لَا يَضُرُّ..." (seg 19 di app kita) dan sebelum "وَلَا حَوْلَ وَلَا قُوَّةَ..." (seg 20 di app kita). Dibaca 3x (konsisten di semua sumber).

**Segmen ini TIDAK ADA di 22 segmen `ashar_36_seg01..22` yang sekarang ada di ZIKIR_DATA_DUMP.json.** Frasa yang sama memang sudah ada di app di kategori lain (`pagi_20_perlindungan_dari_kejahatan_makhluk` / `petang_20...`, 3x) — tapi sebagai bagian dari rangkaian Hizb al-Bahr sendiri, ini hilang.

**Rekomendasi:** tambahkan 1 segmen baru `ashar_36_seg19b_audzu_bikalimatillah` (disisipkan antara seg19 dan seg20), arab = teks di atas, jumlah=3, indo = "Aku berlindung dengan kalimat-kalimat Allah yang sempurna dari kejahatan apa yang Dia ciptakan." (bisa reuse persis terjemahan yang sudah dipakai di `pagi_20`/`petang_20`).

### 2. KONFLIK JUMLAH — segmen "Fa-Allahu khairun hafizhan" (seg 16, app kita: jumlah=7)
- **alfajri.com**: eksplisit menulis "Dibaca 7 Kali" sebelum baris ini.
- **fiqihmuslim.com**: mencetak baris Arab-nya berulang 3x (pola formatting situs ini untuk semua bacaan yang disebutkan "3x" di sumber lain) — mengindikasikan 3x, bukan 7x.
- **salawat.com**: eksplisit "(x3)".

**2 dari 3 sumber menunjukkan 3x, hanya alfajri.com yang bilang 7x.** App kita saat ini pakai jumlah=7 (mengikuti alfajri). Kemungkinan besar **jumlah yang benar adalah 3x**, bukan 7x — tapi karena ini menyangkut angka hitungan (bukan cuma redaksi), saya tandai **PERLU KONFIRMASI** ke user sebelum diubah, bukan langsung saya ubah.

### 3. VARIAN TEKS (bukan kesalahan, tapi beda resensi) — 4 titik
Beberapa perbedaan kecil ditemukan antara app kita vs alfajri/fiqihmuslim — semuanya jenis "urutan kata" atau "ada/tidaknya 1 frasa tambahan", wajar untuk teks wirid yang beredar turun-temurun dalam berbagai resensi. Tidak saya ubah sepihak, hanya dicatat:

- **Seg 2**: app kita "مِنَ الشُّكُوكِ وَالظُّنُونِ" (syukuk lalu zhunun); alfajri/fiqihmuslim "مِنَ الظُّنُوْنِ وَالشُّكُوْكِ" (zhunun lalu syukuk) — urutan kata terbalik, makna sama.
- **Seg 5**: alfajri/fiqihmuslim punya frasa tambahan **"وَسَخَّرْتَ الثَّقَلَیْنِ لِسَیِّدِنَا مُحَمَّدٍ صَلَّى االلهُ عَلَیْھِ وَسَلَّمَ"** ("Engkau tundukkan ats-tsaqalain/jin&manusia bagi Nabi Muhammad SAW") yang TIDAK ADA di app kita maupun di salawat.com (2 lawan 2, seri) — kemungkinan besar variasi resensi, bukan kesalahan.
- **Seg 6**: app kita urutan "unsurna...waftah..." (tolonglah dulu, lalu bukakanlah); alfajri urutan "waftah...unsurna..." (bukakanlah dulu, lalu tolonglah) — terbalik.
- **Seg 7**: app kita punya "وَحَضَرِنَا" ("dan saat menetap") yang tidak ada di alfajri/fiqihmuslim ("companion in travel" saja, tanpa "dan menetap").
- **Seg 14**: app kita punya frasa tambahan "قٓ وَالْقُرْآنِ الْمَجِيدِ وِقَايَتُنَا" (klausa ke-6 "Qaf, demi Al-Qur'an yang mulia, penjagaan kami") yang tidak ada di alfajri/fiqihmuslim (mereka berhenti di 5 klausa "Bismillah...Ha Mim Ain Sin Qaf").

**Rekomendasi:** biarkan apa adanya (kemungkinan app kita memang mengikuti resensi tawajjuhat.net yang sedikit lebih panjang/berbeda dari resensi yang beredar di alfajri/fiqihmuslim) — kecuali user ingin diseragamkan ke versi yang lebih umum beredar.

### Seg 9 (Yasin 1-9): disingkat jadi elipsis di app kita
App kita hanya menulis "يس وَالْقُرْآنِ الْحَكِيمِ ... (QS. Yasin: 1-9, lanjut hingga) ...فَأَغْشَيْنَاهُمْ" (diringkas), sementara alfajri/fiqihmuslim menuliskan ayat 1-9 secara utuh. Ini bukan kesalahan (Yasin 1-9 adalah teks Qur'an baku yang tidak perlu diverifikasi ulang), tapi kalau mau lebih lengkap sesuai gaya segmen lain, bisa diketik penuh. Opsional, bukan temuan yang perlu diperbaiki.

## Status per segmen

| Seg | Status | Catatan |
|---|---|---|
| 1 | ADA VARIAN | Beberapa sumber tak pakai "يَا اللهُ" di awal / fiqihmuslim tambahkan Basmalah di depan — variasi lazim, teks app kita valid |
| 2 | ADA VARIAN | Urutan "syukuk/zhunun" terbalik vs 2 sumber (lihat di atas) |
| 3 | COCOK | Ayat QS. Al-Ahzab 11-12, sesuai semua sumber |
| 4 | COCOK | Sesuai alfajri/fiqihmuslim, 3x |
| 5 | ADA VARIAN | Kemungkinan ada frasa "tsaqalain" yang hilang (lihat di atas) — 2 vs 2 sumber, tidak konklusif |
| 6 | ADA VARIAN | Urutan unsurna/waftah terbalik (lihat di atas) |
| 7 | ADA VARIAN | App kita punya "wa hadharina" tambahan (lihat di atas) |
| 8 | COCOK | QS. Yasin 66-67, sesuai |
| 9 | COCOK (disingkat) | QS. Yasin 1-9, app kita elipsis — opsional dilengkapi |
| 10 | COCOK | "Syahatil wujuh", 3x, sesuai |
| 11 | COCOK | Sesuai, termasuk huruf muqatha'ah |
| 12 | COCOK | "Ha Mim" 7x, sesuai semua sumber |
| 13 | COCOK | QS. Ghafir 1-3, sesuai |
| 14 | ADA VARIAN | App kita punya klausa "Qaf" tambahan (lihat di atas) |
| 15 | COCOK | Sesuai, 1x |
| 16 | **KONFLIK JUMLAH** | Lihat Temuan #2 — kemungkinan 3x, bukan 7x, PERLU KONFIRMASI |
| 17 | COCOK | QS. Al-A'raf 196, 3x, sesuai |
| 18 | COCOK | QS. At-Taubah 129, 3x, sesuai |
| 19 | COCOK | Bismillahilladzi la yadhurru, 3x, sesuai |
| — | **HILANG** | Lihat Temuan #1 — "A'udzu bikalimatillahit-tammati" 3x, tidak ada di app kita |
| 20 | COCOK | La hawla wala quwwata, 3x, sesuai |
| 21 | COCOK | Shalawat penutup, sesuai |
| 22 | COCOK | Do'a penutup Hizb al-Bahr, sesuai (tidak ada di 2 sumber web ini karena mereka tidak menyertakan do'a penutup terpisah, tapi teks ini sudah pernah diverifikasi di riset TAWAJJUHAT_KONTEN.md sebelumnya) |

Field `latin` tetap saya biarkan `null` untuk semua segmen — tidak ditemukan transliterasi Latin yang cukup meyakinkan/konsisten di 3 sumber ini untuk diusulkan (alfajri.com tidak menyediakan Latin sama sekali, fiqihmuslim.com juga tidak).

## Ringkasan untuk keputusan user
1. **Tambahkan segmen yang hilang** ("A'udzu bikalimatillahit-tammati", 3x) — direkomendasikan kuat (3/3 sumber tambahan sepakat).
2. **Ubah jumlah seg 16 dari 7x ke 3x?** — 2 dari 3 sumber bilang 3x, tapi bukan bulat unanimous. Perlu konfirmasi user.
3. Varian kecil di seg 2, 5, 6, 7, 14 — direkomendasikan **dibiarkan apa adanya** (perbedaan resensi wajar, bukan kesalahan), kecuali user minta diseragamkan.
