package info.smaalbayan.zikir.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import info.smaalbayan.zikir.data.ZikirItem

/** Kartu grid generik - dipakai untuk daftar golongan (beranda) maupun daftar kategori (jenis). */
@Composable
fun KategoriCard(nama: String, icon: ImageVector, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f)
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier
                    .padding(top = 12.dp, bottom = 12.dp)
                    .size(40.dp),
                tint = MaterialTheme.colorScheme.primary,
            )
            Text(
                text = nama,
                style = MaterialTheme.typography.titleMedium,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
fun ZikirListRow(item: ZikirItem, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = item.judul,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = item.arab,
                    style = MaterialTheme.typography.bodyLarge,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                if (item.latin != null) {
                    Text(
                        text = item.latin,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
            if (item.jumlah != null) {
                Text(
                    text = "${item.jumlah}x",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                )
            }
        }
    }
}

/**
 * Faktor pengecil supaya total lebar [lebarAlami] tidak pernah melebihi [maxWidthDp] yang
 * tersedia di layar - dipakai baris tombol Prev/Counter/Next agar tak pernah terpotong/keluar
 * layar walau ukuran tombol di pengaturan diset besar.
 */
fun hitungSkalaMuat(maxWidthDp: Dp, lebarAlami: Dp): Float {
    if (lebarAlami <= maxWidthDp || lebarAlami.value <= 0f) return 1f
    // Sengaja tidak diberi batas bawah tinggi - lebih baik tombol mengecil
    // daripada terpotong/hilang di luar layar seperti sebelumnya.
    return (maxWidthDp / lebarAlami).coerceIn(0.15f, 1f)
}

/**
 * Tombol lanjut ke item berikutnya - dipakai di layar detail counter maupun detail biasa.
 */
@Composable
fun NextButton(onClick: () -> Unit, modifier: Modifier = Modifier, size: Dp = 72.dp) {
    FilledIconButton(
        onClick = onClick,
        modifier = modifier.size(size),
        shape = CircleShape,
        colors = IconButtonDefaults.filledIconButtonColors(
            containerColor = MaterialTheme.colorScheme.secondary,
            contentColor = MaterialTheme.colorScheme.onSecondary,
        ),
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
            contentDescription = "Berikutnya",
            modifier = Modifier.size(size * 0.45f),
        )
    }
}

/**
 * Tombol kembali ke item sebelumnya - pasangan dari [NextButton].
 */
@Composable
fun PrevButton(onClick: () -> Unit, modifier: Modifier = Modifier, size: Dp = 72.dp) {
    FilledIconButton(
        onClick = onClick,
        modifier = modifier.size(size),
        shape = CircleShape,
        colors = IconButtonDefaults.filledIconButtonColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer,
            contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
        ),
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = "Sebelumnya",
            modifier = Modifier.size(size * 0.45f),
        )
    }
}

/**
 * Tombol penutup rangkaian zikir - tampil menggantikan [NextButton] di item terakhir kategori.
 */
@Composable
fun FinishButton(onClick: () -> Unit, modifier: Modifier = Modifier, height: Dp = 72.dp) {
    Button(
        onClick = onClick,
        modifier = modifier.height(height),
        shape = RoundedCornerShape(percent = 50),
    ) {
        Icon(
            imageVector = Icons.Filled.Check,
            contentDescription = null,
            modifier = Modifier.size(height * 0.4f),
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = "Selesai", style = MaterialTheme.typography.titleMedium)
    }
}

/**
 * Isi detail zikir (arab/latin/indo) dipakai bersama oleh detail biasa dan detail counter.
 * Bagian mana yang tampil mengikuti pengaturan bahasa aktif.
 */
@Composable
fun ZikirContentBlock(
    item: ZikirItem,
    showArab: Boolean,
    showLatin: Boolean,
    showIndo: Boolean,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(16.dp),
    ) {
        Text(text = item.judul, style = MaterialTheme.typography.headlineSmall)
        if (showArab) {
            Text(
                text = item.arab,
                style = MaterialTheme.typography.headlineSmall,
                textAlign = androidx.compose.ui.text.style.TextAlign.End,
                modifier = Modifier.fillMaxWidth(),
            )
        }
        if (showLatin && item.latin != null) {
            Text(
                text = item.latin,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.primary,
            )
        }
        if (showIndo) {
            Text(
                text = item.indo,
                style = MaterialTheme.typography.bodyMedium,
            )
        }
    }
}
