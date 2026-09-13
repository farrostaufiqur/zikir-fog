# Sumber Zikir — Rekap & Kebijakan Isi

Rangka awal aplikasi ini berasal dari kitab **At-Tawajjuhat** (Hidayatullah), diriset di
`TAWAJJUHAT_KONTEN.md` dan diverifikasi di berkas `VERIFIKASI_ULANG_*.md`.

Sejak **2026-09-08** isinya diperketat: setiap item wajib mengisi field `sumber`, dan
bagian yang tidak punya riwayat dari Nabi ﷺ dihapus atas permintaan pengguna.

## Sumber yang dipakai

| Kitab | Keterangan |
|---|---|
| **Shahih Bukhari & Shahih Muslim** | Sumber primer |
| **Sunan Abu Dawud, Tirmidzi, An-Nasa'i, Ibnu Majah, Musnad Ahmad** | Sumber primer |
| **Hishnul Muslim** (Sa'id bin Ali al-Qahthani) | Rujukan susunan dzikir pagi/petang & setelah shalat |
| **Al-Adzkar** (Imam An-Nawawi) | Rujukan dzikir shalat & qiyamullail |
| **At-Tawajjuhat** (Hidayatullah) | Rangka wirid awal; bagian yang tersisa ditandai jelas di modal sumber |

## Yang dihapus (2026-09-08)

| Bagian | Alasan |
|---|---|
| Kategori **Setelah Shalat Fajar / Shubuh / Dhuha / Zhuhur / Ashar** | Wirid gubahan & bilangan tanpa riwayat dari Nabi ﷺ. Hanya "Setelah Shalat Fardhu" yang dipertahankan. |
| **Hizb al-Bahr** (23 item) | Susunan Imam Abul Hasan Asy-Syadzili, bukan riwayat Nabi ﷺ |
| **Hizb al-Sakran** (4) & **Hizb al-Akbar** (10) | Susunan ulama, bukan riwayat Nabi ﷺ |
| Seluruh golongan **Dzikir Jama'i** (21 item) | Ratib/qasidah, bukan riwayat Nabi ﷺ |
| **Do'a Dhuha masyhur** ("Allahumma innadh-dhuha'a dhuha'uk") | Bukan hadits marfu' |

Tiga item bersanad dari kategori Shubuh **diselamatkan** ke "Setelah Shalat Fardhu"
(`fardhu_tmb_07..09`): tahlil `yuhyi wa yumit` 10x (HR. Tirmidzi 3474), `Allahumma ajirni
minan-nar` 7x (HR. Abu Dawud 5079), dan do'a ilmu/rezeki/amal seusai Subuh (HR. Ibnu Majah 925).

Berkas `ZikirContentJamai.kt` dihapus. Isi lama masih ada di `ZIKIR_DATA_DUMP.json`,
`TAWAJJUHAT_KONTEN.md`, dan riwayat git bila sewaktu-waktu perlu dirujuk.

## Isi akhir per kategori (144 item)

| Golongan | Kategori | Item |
|---|---|---|
| Zikir Pagi & Petang | Zikir Pagi | 39 |
| Zikir Pagi & Petang | Zikir Petang | 39 |
| Dzikir Setelah Shalat Fardhu | Setelah Shalat Fardhu | 15 |
| Dzikir Qiyamullail / Tahajud | Qiyamullail / Tahajud | 24 |
| Bacaan Dalam Shalat | Rangkaian Bacaan Shalat | 16 |
| Bacaan Dalam Shalat | Variasi & Tambahan | 11 |

## Urutan

Urutan tiap kategori disusun ulang mengikuti riwayat dan kebiasaan baca di Indonesia:

- **Zikir Pagi & Petang** — ta'awwudz → Al-Fatihah → Al-Baqarah 1–5 → Ayat Kursi → tiga Qul
  → Al-Hasyr 22–24 → Ar-Rum 17–19 → do'a pembuka waktu → istighfar → do'a perlindungan →
  do'a permohonan → tasbih & tahlil berbilangan → shalawat & hamdalah penutup.
  Perbaikan: pada Zikir Petang, "Allahumma bika amsaina" sebelumnya tercetak sebagai item
  **pertama** (sebelum ta'awwudz) — kini sejajar dengan posisinya di Zikir Pagi.
- **Setelah Shalat Fardhu** — istighfar 3x → `Allahumma antas-salam` → tahlil panjang
  (HR. Muslim 594) → `la mani'a lima a'thaita` → `a'inni 'ala dzikrika` → Ayat Kursi →
  Al-Mu'awwidzat → tasbih/tahmid/takbir **33-33-33** → tahlil penggenap seratus →
  do'a perlindungan → tiga item khusus Subuh & Maghrib.
  Perbaikan: takbir diubah **34x → 33x** agar konsisten dengan riwayat HR. Muslim no. 597
  yang dipakai (33-33-33 + tahlil = 100). Riwayat 34x tanpa tahlil penutup dicatat di modal.
- **Qiyamullail** — lima do'a bersanad lebih dulu sesuai tuntunan (do'a bangun malam →
  Ali 'Imran 190–194 → iftitah tahajud → `lakal-hamdu anta qayyimus-samawat` →
  `ya muqallibal-qulub`), baru rangkaian wirid At-Tawajjuhat yang tersisa.
- **Variasi & Tambahan (shalat)** — diurut mengikuti gerakan shalat: iftitah → ruku' →
  i'tidal → sujud → tasyahud → sebelum salam → qunut.
- **Rangkaian Bacaan Shalat** — sudah urut sejak awal, tidak diubah.

## Ikon sumber

Field `sumber` **tidak lagi tampil di halaman zikir**. Di atas teks zikir ada ikon tanda
tanya kecil (`Icons.AutoMirrored.Outlined.HelpOutline`, 18dp) yang membuka modal berisi
judul + rujukan (`SumberDialog` di `ui/Components.kt`). Ikon ini muncul di layar detail
biasa maupun detail counter karena keduanya memakai `ZikirContentBlock` yang sama.

## Item At-Tawajjuhat yang masih ada dan cara penandaannya

Sebagian item di Qiyamullail tetap dipertahankan karena **lafalnya** bersumber dari
Al-Qur'an atau hadits, meski **bilangannya** dari susunan At-Tawajjuhat. Modal sumbernya
menyebut hal itu apa adanya, mis.:

> QS. Al-Kahf 39. Bilangan 11x di sini: Susunan wirid At-Tawajjuhat (Hidayatullah), bukan
> bilangan yang ditetapkan Nabi ﷺ.

Dua item yang lafalnya sendiri belum ditemukan riwayat marfu'-nya (`qiyam_37a`, `qiyam_37b`
munajat pembuka, `qiyam_37h`, dan `qiyam_40d` Ya Fattahu ya 'Alim) ditandai eksplisit:
"Belum ditemukan riwayat marfu' dengan lafal ini" / "Bukan riwayat dari Nabi ﷺ". **Bila
ingin ikut dihapus, tinggal keluarkan id-nya dari `qiyamullailTahajudItems`.**

## Catatan verifikasi

Nomor hadits mengikuti penomoran yang lazim dipakai (Bukhari/Muslim: penomoran Fu'ad Abdul
Baqi; Sunan: penomoran standar). Nomor dicantumkan hanya bila mantap; selebihnya cukup nama
kitab + perawi. **Sebaiknya di-spot-check ustadz sebelum rilis Play Store** — bila ada yang
meleset, cukup ubah field `sumber`, teks dzikirnya tidak terpengaruh.
