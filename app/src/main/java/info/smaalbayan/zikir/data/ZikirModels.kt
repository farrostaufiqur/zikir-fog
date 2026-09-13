package info.smaalbayan.zikir.data

import androidx.compose.ui.graphics.vector.ImageVector

data class ZikirItem(
    val id: String,
    val judul: String,
    val arab: String,
    // Null untuk teks yang belum ada transliterasi Latin terverifikasi (mis. hizib panjang) -
    // ditampilkan tanpa baris Latin daripada menebak transliterasinya.
    val latin: String?,
    val indo: String,
    val jumlah: Int? = null,
    // Rujukan hadits/kitab untuk item yang diambil dari luar At-Tawajjuhat (Hisnul Muslim,
    // Al-Adzkar An-Nawawi, Kutubus-Sittah). Null untuk item Tawajjuhat - sumbernya sudah
    // dicatat di TAWAJJUHAT_KONTEN.md, tidak diulang per item.
    val sumber: String? = null,
)

/** Kategori berisi daftar zikir individual - level ke-3 (setelah golongan & jenis). */
data class ZikirKategori(
    val id: String,
    val nama: String,
    val icon: ImageVector,
    val items: List<ZikirItem>,
)

/** Golongan besar zikir (level teratas di beranda), berisi beberapa kategori. */
data class ZikirGolongan(
    val id: String,
    val nama: String,
    val icon: ImageVector,
    val kategoriList: List<ZikirKategori>,
)
