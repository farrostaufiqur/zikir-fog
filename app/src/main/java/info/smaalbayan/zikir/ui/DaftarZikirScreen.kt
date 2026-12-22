package info.smaalbayan.zikir.ui

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import info.smaalbayan.zikir.data.ZikirData

@Composable
fun DaftarZikirScreen(
    kategoriId: String,
    onItemClick: (String, String) -> Unit,
    onBack: () -> Unit,
    onSettingsClick: () -> Unit,
) {
    val kategori = ZikirData.kategori(kategoriId) ?: return

    ZikirScaffold(
        title = kategori.nama,
        showBack = true,
        onBack = onBack,
        onSettingsClick = onSettingsClick,
    ) { padding ->
        LazyColumn(
            modifier = Modifier.isiLayar(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            items(kategori.items) { item ->
                ZikirListRow(item = item, onClick = { onItemClick(kategori.id, item.id) })
            }
        }
    }
}
