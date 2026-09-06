package info.smaalbayan.zikir.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import info.smaalbayan.zikir.data.SettingsState
import info.smaalbayan.zikir.data.ZikirData

private val NAV_BUTTON_BASE_SIZE = 64.dp
private val NAV_ROW_SPACING = 16.dp
private const val FINISH_WIDTH_FACTOR = 2.6f

@Composable
fun DetailZikirScreen(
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

    ZikirScaffold(
        title = item.judul,
        showBack = true,
        onBack = onBack,
        onSettingsClick = onSettingsClick,
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize()) {
            ZikirContentBlock(
                item = item,
                showArab = settings.showArab,
                showLatin = settings.showLatin,
                showIndo = settings.showIndo,
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp),
            )

            BoxWithConstraints(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 20.dp, horizontal = 12.dp),
            ) {
                val navBase = NAV_BUTTON_BASE_SIZE * settings.buttonScale
                val prevLebar = if (onPrev != null) navBase else 0.dp
                val nextLebar = if (onNext != null) {
                    navBase
                } else if (onFinish != null) {
                    navBase * FINISH_WIDTH_FACTOR
                } else {
                    0.dp
                }
                val jumlahCelah = if (onPrev != null && (onNext != null || onFinish != null)) 1 else 0
                val lebarAlami = prevLebar + nextLebar + NAV_ROW_SPACING * jumlahCelah
                val skala = hitungSkalaMuat(maxWidth, lebarAlami)
                val navButtonSize = navBase * skala

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(NAV_ROW_SPACING * skala, Alignment.CenterHorizontally),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    if (onPrev != null) {
                        PrevButton(onClick = onPrev, size = navButtonSize)
                    }
                    if (onNext != null) {
                        NextButton(onClick = onNext, size = navButtonSize)
                    } else if (onFinish != null) {
                        FinishButton(onClick = onFinish, height = navButtonSize)
                    }
                }
            }
        }
    }
}
