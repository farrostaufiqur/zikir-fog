package info.smaalbayan.zikir.ui

import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.draw.clip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import info.smaalbayan.zikir.data.SettingsState
import info.smaalbayan.zikir.data.ZikirData
import info.smaalbayan.zikir.sound.CounterFeedback

private val COUNTER_BUTTON_BASE_SIZE = 120.dp
private val NAV_BUTTON_BASE_SIZE = 64.dp
private val NAV_ROW_SPACING = 16.dp
// Tombol Selesai (ikon+teks "Selesai") jauh lebih lebar dari lingkaran Prev/Next
// berukuran sama - dipakai supaya perhitungan muat-layar tidak meleset dan
// membuat tombol terpotong/keluar layar.
private const val FINISH_WIDTH_FACTOR = 2.6f

@Composable
fun DetailCounterScreen(
    kategoriId: String,
    itemId: String,
    settings: SettingsState,
    onBack: () -> Unit,
    onSettingsClick: () -> Unit,
    onPrev: (() -> Unit)? = null,
    onNext: (() -> Unit)? = null,
    onFinish: (() -> Unit)? = null,
) {
    val item = ZikirData.item(kategoriId, itemId) ?: return
    val context = LocalContext.current

    // Mulai dari angka awal setiap layar ini dibuka; tetap tersimpan saat mampir ke Pengaturan atau layar diputar.
    var hitungan by rememberSaveable(itemId) { mutableIntStateOf(item.jumlah ?: 0) }
    val feedback = remember { CounterFeedback(context) }
    DisposableEffect(Unit) {
        onDispose { feedback.release() }
    }

    ZikirScaffold(
        title = item.judul,
        showBack = true,
        onBack = onBack,
        onSettingsClick = onSettingsClick,
    ) { padding ->
        SusunBacaan(padding, bacaan = { m ->
            ZikirContentBlock(
                item = item,
                showArab = settings.showArab,
                showLatin = settings.showLatin,
                showIndo = settings.showIndo,
                modifier = m
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp),
            )
        }, tombol = { m ->
            BoxWithConstraints(modifier = m) {
                val counterBase = COUNTER_BUTTON_BASE_SIZE * settings.buttonScale
                val navBase = NAV_BUTTON_BASE_SIZE * settings.buttonScale
                val prevLebar = if (onPrev != null) navBase else 0.dp
                val nextLebar = if (onNext != null) {
                    navBase
                } else if (onFinish != null) {
                    navBase * FINISH_WIDTH_FACTOR
                } else {
                    0.dp
                }
                val jumlahCelah = (if (onPrev != null) 1 else 0) + (if (onNext != null || onFinish != null) 1 else 0)
                val lebarAlami = counterBase + prevLebar + nextLebar + NAV_ROW_SPACING * jumlahCelah
                val skala = hitungSkalaMuat(maxWidth, lebarAlami)
                val counterSize = counterBase * skala
                val navButtonSize = navBase * skala

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(NAV_ROW_SPACING * skala, Alignment.CenterHorizontally),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    if (onPrev != null) {
                        PrevButton(onClick = onPrev, size = navButtonSize)
                    }

                    Box(
                        modifier = Modifier
                            .size(counterSize)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primary)
                            .clickable {
                                hitungan -= 1
                                if (hitungan <= 0) {
                                    feedback.mencapaiNolAtauMinus(settings.soundVolume, settings.soundMuted)
                                } else {
                                    feedback.tekanCounter(settings.soundVolume, settings.soundMuted)
                                }
                            },
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = "${hitungan}x",
                            maxLines = 1,
                            softWrap = false,
                            // angka mengikuti ukuran lingkaran, bukan ukuran teks, supaya "1000x" tidak terpotong
                            style = MaterialTheme.typography.displaySmall.copy(
                                fontSize = with(LocalDensity.current) { (counterSize * 1.35f / ("${hitungan}x".length + 1).coerceAtLeast(4)).toSp() },
                            ),
                            color = MaterialTheme.colorScheme.onPrimary,
                        )
                    }

                    if (onNext != null) {
                        NextButton(onClick = onNext, size = navButtonSize)
                    } else if (onFinish != null) {
                        FinishButton(onClick = onFinish, height = navButtonSize)
                    }
                }
            }
        })
    }
}
