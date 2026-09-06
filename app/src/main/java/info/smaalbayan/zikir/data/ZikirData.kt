package info.smaalbayan.zikir.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.CompareArrows
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Bedtime
import androidx.compose.material.icons.filled.FormatListNumbered
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.NightsStay
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material.icons.filled.WbCloudy
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material.icons.filled.WbTwilight

/**
 * Konten dzikir aplikasi. Isi dari kitab At-Tawajjuhat (Hidayatullah), diriset & diverifikasi
 * di TAWAJJUHAT_KONTEN.md sebelum diimpor ke sini - baca file itu untuk sumber, status
 * verifikasi tiap item, dan daftar bagian yang sengaja belum disertakan (mis. Hizb al-Bahr,
 * Hizb al-Sakran, Hizb al-Akbar, Maghrib/Isya, dan satu frasa di Dzikir Jama'i yang belum
 * terverifikasi).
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
            nama = "Do'a & Wirid Setelah Shalat",
            icon = Icons.AutoMirrored.Filled.MenuBook,
            kategoriList = listOf(
                ZikirKategori(
                    id = "setelah_shalat",
                    nama = "Setelah Shalat Fardhu",
                    icon = Icons.Filled.SelfImprovement,
                    items = listOf(
                        ZikirItem(
                            id = "istighfar",
                            judul = "Istighfar",
                            arab = "أَسْتَغْفِرُ اللّٰهَ",
                            latin = "Astagfirullāh",
                            indo = "Aku memohon ampun kepada Allah",
                            jumlah = 3,
                        ),
                        ZikirItem(
                            id = "doa_salam",
                            judul = "Doa Setelah Salam",
                            arab = "اللَّهُمَّ أَنْتَ السَّلَامُ وَمِنْكَ السَّلَامُ تَبَارَكْتَ يَا ذَا الْجَلَالِ وَالْإِكْرَامِ",
                            latin = "Allāhumma antas-salām, wa minkas-salām, tabārakta yā dzal-jalāli wal-ikrām",
                            indo = "Ya Allah, Engkaulah As-Salam (Yang Maha Sejahtera), dan dari-Mu kesejahteraan itu berasal. Maha Berkah Engkau, wahai Pemilik keagungan dan kemuliaan.",
                            jumlah = null,
                        ),
                        ZikirItem(
                            id = "subhanallah",
                            judul = "Subhanallah",
                            arab = "سُبْحَانَ اللّٰهِ",
                            latin = "Subḥānallāh",
                            indo = "Maha Suci Allah",
                            jumlah = 33,
                        ),
                        ZikirItem(
                            id = "alhamdulillah",
                            judul = "Alhamdulillah",
                            arab = "الْحَمْدُ لِلّٰهِ",
                            latin = "Alḥamdulillāh",
                            indo = "Segala puji bagi Allah",
                            jumlah = 33,
                        ),
                        ZikirItem(
                            id = "allahu_akbar",
                            judul = "Allahu Akbar",
                            arab = "اللّٰهُ أَكْبَرُ",
                            latin = "Allāhu Akbar",
                            indo = "Allah Maha Besar",
                            jumlah = 34,
                        ),
                        ZikirItem(
                            id = "penutup_tahlil",
                            judul = "Penutup (Tahlil)",
                            arab = "لَا إِلَٰهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، لَهُ الْمُلْكُ وَلَهُ الْحَمْدُ وَهُوَ عَلَى كُلِّ شَيْءٍ قَدِيرٌ",
                            latin = "Lā ilāha illallāhu waḥdahu lā syarīka lah, lahul-mulku wa lahul-ḥamdu wa huwa 'alā kulli syai'in qadīr",
                            indo = "Tidak ada Tuhan yang berhak disembah selain Allah, satu-satunya, tidak ada sekutu bagi-Nya. Bagi-Nya kerajaan dan bagi-Nya pujian, dan Dia Maha Kuasa atas segala sesuatu.",
                            jumlah = 1,
                        ),
                    ),
                ),
                ZikirKategori(
                    id = "setelah_shalat_fajar",
                    nama = "Setelah Shalat Fajar",
                    icon = Icons.Filled.WbTwilight,
                    items = setelahShalatFajarItems,
                ),
                ZikirKategori(
                    id = "setelah_shalat_shubuh",
                    nama = "Setelah Shalat Shubuh",
                    icon = Icons.Filled.WbTwilight,
                    items = setelahShalatShubuhItems,
                ),
                ZikirKategori(
                    id = "setelah_shalat_dhuha",
                    nama = "Setelah Shalat Dhuha",
                    icon = Icons.Filled.WbSunny,
                    items = setelahShalatDhuhaItems,
                ),
                ZikirKategori(
                    id = "wirid_tambahan_zhuhur",
                    nama = "Wirid Tambahan Zhuhur",
                    icon = Icons.Filled.WbSunny,
                    items = wiridTambahanZhuhurItems,
                ),
                ZikirKategori(
                    id = "setelah_shalat_ashar",
                    nama = "Setelah Shalat Ashar",
                    icon = Icons.Filled.WbCloudy,
                    items = setelahShalatAsharItems,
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
            id = "jamai_golongan",
            nama = "Dzikir Jama'i",
            icon = Icons.Filled.Groups,
            kategoriList = listOf(
                ZikirKategori(
                    id = "dzikir_jamai",
                    nama = "Dzikir Jama'i",
                    icon = Icons.Filled.Groups,
                    items = dzikirJamaiItems,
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
