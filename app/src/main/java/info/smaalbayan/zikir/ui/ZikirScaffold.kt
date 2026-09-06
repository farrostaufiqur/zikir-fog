package info.smaalbayan.zikir.ui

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
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title) },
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
