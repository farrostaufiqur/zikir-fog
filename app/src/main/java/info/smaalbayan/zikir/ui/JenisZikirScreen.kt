package info.smaalbayan.zikir.ui

import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import info.smaalbayan.zikir.data.ZikirData

/** Level ke-2: daftar kategori (jenis) di dalam satu golongan, mis. "Zikir Pagi" & "Zikir Petang". */
@Composable
fun JenisZikirScreen(
    golonganId: String,
    onKategoriClick: (String) -> Unit,
    onBack: () -> Unit,
    onSettingsClick: () -> Unit,
) {
    val golongan = ZikirData.golongan(golonganId) ?: return

    ZikirScaffold(
        title = golongan.nama,
        showBack = true,
        onBack = onBack,
        onSettingsClick = onSettingsClick,
    ) { padding ->
        LazyVerticalGrid(
            columns = GridCells.Adaptive(if (LocalConfiguration.current.screenWidthDp < 480) 130.dp else 180.dp),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.padding(padding),
        ) {
            items(golongan.kategoriList) { kategori ->
                KategoriCard(
                    nama = kategori.nama,
                    icon = kategori.icon,
                    onClick = { onKategoriClick(kategori.id) },
                )
            }
        }
    }
}
