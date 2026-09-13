package info.smaalbayan.zikir.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.CompareArrows
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Bedtime
import androidx.compose.material.icons.filled.FormatListNumbered
import androidx.compose.material.icons.filled.NightsStay
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material.icons.filled.WbTwilight

/**
 * Konten dzikir aplikasi. Rangka awalnya dari kitab At-Tawajjuhat (Hidayatullah), diriset di
 * TAWAJJUHAT_KONTEN.md, lalu diperkaya dari Hishnul Muslim, Al-Adzkar An-Nawawi, dan
 * Kutubus-Sittah. Setiap item wajib mengisi field `sumber`; isinya tampil lewat ikon tanda
 * tanya di layar detail. Rekap sumber per item: SUMBER_TAMBAHAN.md.
 *
 * 2026-09-08, atas permintaan pengguna, bagian tanpa riwayat dari Nabi dihapus: kategori
 * setelah shalat per-waktu (Fajar/Shubuh/Dhuha/Zhuhur/Ashar termasuk Hizb al-Bahr), Hizb
 * al-Sakran & Hizb al-Akbar di Qiyamullail, seluruh golongan Dzikir Jama'i, dan do'a Dhuha
 * masyhur. Item bersanad dari kategori Shubuh dipindahkan ke Setelah Shalat Fardhu.
 */
object ZikirData {

    val golonganList: List<ZikirGolongan> = listOf(
        ZikirGolongan(
            id = "pagi_petang_golongan",
            nama = "Zikir Pagi & Petang",
            icon = Icons.Filled.WbTwilight,
            kategoriList = listOf(
                ZikirKategori(
                    id = "zikir_pagi",
                    nama = "Zikir Pagi",
                    icon = Icons.Filled.WbSunny,
                    items = zikirPagiItems,
                ),
                ZikirKategori(
                    id = "zikir_petang",
                    nama = "Zikir Petang",
                    icon = Icons.Filled.NightsStay,
                    items = zikirPetangItems,
                ),
            ),
        ),
        ZikirGolongan(
            id = "doa_setelah_shalat_golongan",
            nama = "Dzikir Setelah Shalat Fardhu",
            icon = Icons.AutoMirrored.Filled.MenuBook,
            kategoriList = listOf(
                ZikirKategori(
                    id = "setelah_shalat",
                    nama = "Setelah Shalat Fardhu",
                    icon = Icons.Filled.SelfImprovement,
                    items = setelahShalatFardhuItems,
                ),
            ),
        ),
        ZikirGolongan(
            id = "qiyamullail_golongan",
            nama = "Dzikir Qiyamullail / Tahajud",
            icon = Icons.Filled.Bedtime,
            kategoriList = listOf(
                ZikirKategori(
                    id = "qiyamullail_tahajud",
                    nama = "Qiyamullail / Tahajud",
                    icon = Icons.Filled.Bedtime,
                    items = qiyamullailTahajudItems,
                ),
            ),
        ),
        ZikirGolongan(
            id = "bacaan_shalat_golongan",
            nama = "Bacaan Dalam Shalat",
            icon = Icons.Filled.RecordVoiceOver,
            kategoriList = listOf(
                ZikirKategori(
                    id = "rangkaian_bacaan_shalat",
                    nama = "Rangkaian Bacaan Shalat",
                    icon = Icons.Filled.FormatListNumbered,
                    items = rangkaianBacaanShalatItems,
                ),
                ZikirKategori(
                    id = "variasi_tambahan_shalat",
                    nama = "Variasi & Tambahan",
                    icon = Icons.AutoMirrored.Filled.CompareArrows,
                    items = variasiTambahanShalatItems,
                ),
            ),
        ),
    )

    fun golongan(id: String): ZikirGolongan? = golonganList.find { it.id == id }

    fun kategori(id: String): ZikirKategori? =
        golonganList.firstNotNullOfOrNull { golongan -> golongan.kategoriList.find { it.id == id } }

    /** Golongan yang menaungi [kategoriId] - dipakai tombol back agar tidak bergantung pada back stack. */
    fun golonganIdFor(kategoriId: String): String? =
        golonganList.find { golongan -> golongan.kategoriList.any { it.id == kategoriId } }?.id

    fun item(kategoriId: String, itemId: String): ZikirItem? =
        kategori(kategoriId)?.items?.find { it.id == itemId }

    /** Item setelah [itemId] di kategori yang sama, atau null bila sudah item terakhir. */
    fun nextItem(kategoriId: String, itemId: String): ZikirItem? {
        val items = kategori(kategoriId)?.items ?: return null
        val idx = items.indexOfFirst { it.id == itemId }
        if (idx == -1 || idx + 1 >= items.size) return null
        return items[idx + 1]
    }

    /** Item sebelum [itemId] di kategori yang sama, atau null bila sudah item pertama. */
    fun prevItem(kategoriId: String, itemId: String): ZikirItem? {
        val items = kategori(kategoriId)?.items ?: return null
        val idx = items.indexOfFirst { it.id == itemId }
        if (idx <= 0) return null
        return items[idx - 1]
    }
}
