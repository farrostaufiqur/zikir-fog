package info.smaalbayan.zikir.ui

import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import info.smaalbayan.zikir.data.ZikirData

@Composable
fun BerandaScreen(
    onGolonganClick: (String) -> Unit,
    onSettingsClick: () -> Unit,
) {
    ZikirScaffold(title = "Zikir", onSettingsClick = onSettingsClick) { padding ->
        LazyVerticalGrid(
            columns = GridCells.Adaptive(if (LocalConfiguration.current.screenWidthDp < 480) 130.dp else 180.dp),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(12.dp),
            verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(12.dp),
            modifier = Modifier.padding(padding),
        ) {
            items(ZikirData.golonganList) { golongan ->
                KategoriCard(
                    nama = golongan.nama,
                    icon = golongan.icon,
                    onClick = { onGolonganClick(golongan.id) },
                )
            }
        }
    }
}
