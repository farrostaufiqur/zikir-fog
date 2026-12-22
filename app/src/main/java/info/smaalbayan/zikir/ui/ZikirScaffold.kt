package info.smaalbayan.zikir.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.union
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable

/**
 * Top bar bersama untuk semua layar. Tombol pengaturan selalu tampil kecuali
 * di layar pengaturan itu sendiri (showSettings = false).
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ZikirScaffold(
    title: String,
    showBack: Boolean = false,
    showSettings: Boolean = true,
    onBack: () -> Unit = {},
    onSettingsClick: () -> Unit = {},
    content: @Composable (PaddingValues) -> Unit,
) {
    // Bilah status disembunyikan, jadi takik kamera harus dihindari sendiri.
    val tepi = WindowInsets.systemBars.union(WindowInsets.displayCutout)
    Scaffold(
        contentWindowInsets = tepi,
        topBar = {
            TopAppBar(
                windowInsets = tepi.only(WindowInsetsSides.Horizontal + WindowInsetsSides.Top),
                title = { Text(title, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                navigationIcon = {
                    if (showBack) {
                        IconButton(onClick = onBack) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                        }
                    }
                },
                actions = {
                    if (showSettings) {
                        IconButton(onClick = onSettingsClick) {
                            Icon(Icons.Filled.Settings, contentDescription = "Pengaturan")
                        }
                    }
                },
            )
        },
    ) { padding -> content(padding) }
}

/** Lebar baca paling besar; di tablet isi ditengahkan, tidak melar selebar layar. */
val LEBAR_ISI = 760.dp

/** Isi layar bergulir: mengikuti ruang Scaffold, dibatasi dan ditengahkan di layar lebar. */
fun Modifier.isiLayar(padding: PaddingValues): Modifier = this
    .fillMaxSize()
    .padding(padding)
    .wrapContentWidth(Alignment.CenterHorizontally)
    .widthIn(max = LEBAR_ISI)
    .fillMaxWidth()

/** HP mendatar terlalu pendek untuk menumpuk bacaan di atas tombol: tombol dipindah ke sisi kanan. */
@Composable
fun layarPendek(): Boolean = LocalConfiguration.current.let { it.screenHeightDp < 480 && it.screenWidthDp > it.screenHeightDp }

/** Bacaan (bergulir) dan tombol: bertumpuk saat tegak, berdampingan saat mendatar pendek. */
@Composable
fun SusunBacaan(
    padding: PaddingValues,
    bacaan: @Composable (Modifier) -> Unit,
    tombol: @Composable (Modifier) -> Unit,
) {
    if (layarPendek()) {
        Row(Modifier.fillMaxSize().padding(padding), verticalAlignment = Alignment.CenterVertically) {
            bacaan(Modifier.weight(1f).fillMaxHeight())
            tombol(Modifier.weight(0.6f).padding(horizontal = 12.dp))
        }
    } else {
        Column(Modifier.isiLayar(padding)) {
            bacaan(Modifier.weight(1f))
            tombol(Modifier.fillMaxWidth().padding(vertical = 20.dp, horizontal = 12.dp))
        }
    }
}
