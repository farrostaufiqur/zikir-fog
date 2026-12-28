package info.smaalbayan.zikir.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.automirrored.filled.VolumeOff
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.unit.dp
import info.smaalbayan.zikir.data.SettingsState
import kotlin.math.roundToInt

@Composable
fun SettingsScreen(
    settings: SettingsState,
    onFontScaleChange: (Float) -> Unit,
    onShowArabChange: (Boolean) -> Unit,
    onShowLatinChange: (Boolean) -> Unit,
    onShowIndoChange: (Boolean) -> Unit,
    onDarkThemeChange: (Boolean) -> Unit,
    onSoundVolumeChange: (Float) -> Unit,
    onSoundMutedChange: (Boolean) -> Unit,
    onButtonScaleChange: (Float) -> Unit,
    onBack: () -> Unit,
) {
    val bahasaAktifCount = listOf(settings.showArab, settings.showLatin, settings.showIndo).count { it }

    ZikirScaffold(
        title = "Pengaturan",
        showBack = true,
        showSettings = false,
        onBack = onBack,
    ) { padding ->
        Column(
            modifier = Modifier
                .isiLayar(padding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
        ) {
            Text(text = "Ukuran Teks", style = MaterialTheme.typography.titleMedium)
            Text(
                text = "${(settings.fontScale * 100).roundToInt()}%",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary,
            )
            Slider(
                value = settings.fontScale,
                onValueChange = onFontScaleChange,
                valueRange = 0.5f..2.0f,
            )

            Text(
                text = "Tampilkan Bahasa",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(top = 24.dp),
            )
            BahasaCheckboxRow(
                label = "Arab",
                checked = settings.showArab,
                bisaUncheck = bahasaAktifCount > 1,
                onCheckedChange = onShowArabChange,
            )
            BahasaCheckboxRow(
                label = "Latin",
                checked = settings.showLatin,
                bisaUncheck = bahasaAktifCount > 1,
                onCheckedChange = onShowLatinChange,
            )
            BahasaCheckboxRow(
                label = "Indonesia",
                checked = settings.showIndo,
                bisaUncheck = bahasaAktifCount > 1,
                onCheckedChange = onShowIndoChange,
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 24.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "Tema Gelap",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.weight(1f),
                )
                Switch(checked = settings.darkTheme, onCheckedChange = onDarkThemeChange)
            }

            Text(
                text = "Suara Counter",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(top = 24.dp),
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                IconButton(onClick = { onSoundMutedChange(!settings.soundMuted) }) {
                    Icon(
                        imageVector = if (settings.soundMuted) Icons.AutoMirrored.Filled.VolumeOff else Icons.AutoMirrored.Filled.VolumeUp,
                        contentDescription = if (settings.soundMuted) "Aktifkan suara" else "Diamkan suara (mute)",
                    )
                }
                Slider(
                    value = settings.soundVolume,
                    onValueChange = onSoundVolumeChange,
                    valueRange = 0f..1f,
                    enabled = !settings.soundMuted,
                    modifier = Modifier.weight(1f),
                )
            }

            Text(
                text = "Ukuran Tombol",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(top = 24.dp),
            )
            Text(
                text = "${(settings.buttonScale * 100).roundToInt()}%",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary,
            )
            Slider(
                value = settings.buttonScale,
                onValueChange = onButtonScaleChange,
                valueRange = 0.5f..1.5f,
            )

            TautanPrivasi()
        }
    }
}

/** Tautan kebijakan privasi; Google Play mewajibkannya ada di dalam aplikasi. */
@Composable
private fun TautanPrivasi() {
    val pembuka = LocalUriHandler.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 24.dp)
            // runCatching: perangkat tanpa peramban tidak boleh membuat aplikasi berhenti.
            .clickable { runCatching { pembuka.openUri("https://fog.tf/privasi/zikir") } }
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = "Kebijakan privasi",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.weight(1f),
        )
        Icon(
            imageVector = Icons.AutoMirrored.Filled.OpenInNew,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
        )
    }
}

@Composable
private fun BahasaCheckboxRow(
    label: String,
    checked: Boolean,
    bisaUncheck: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Checkbox(
            checked = checked,
            enabled = !checked || bisaUncheck,
            onCheckedChange = onCheckedChange,
        )
        Text(text = label, style = MaterialTheme.typography.bodyLarge)
    }
}
