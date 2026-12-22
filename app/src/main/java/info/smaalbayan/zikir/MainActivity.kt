package info.smaalbayan.zikir

import android.view.WindowManager
import android.os.Build
import android.graphics.Color
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.SideEffect
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import info.smaalbayan.zikir.data.SettingsRepository
import info.smaalbayan.zikir.data.SettingsState
import info.smaalbayan.zikir.data.ZikirData
import info.smaalbayan.zikir.ui.BerandaScreen
import info.smaalbayan.zikir.ui.DaftarZikirScreen
import info.smaalbayan.zikir.ui.DetailCounterScreen
import info.smaalbayan.zikir.ui.DetailZikirScreen
import info.smaalbayan.zikir.ui.JenisZikirScreen
import info.smaalbayan.zikir.ui.SettingsScreen
import info.smaalbayan.zikir.ui.SplashScreen
import info.smaalbayan.zikir.ui.ZikirTheme
import kotlinx.coroutines.launch

/**
 * Rute layar untuk sebuah item: counter kalau jumlahnya lebih dari 1x (perlu dihitung mundur),
 * detail biasa kalau tidak ada target hitungan ATAU cuma 1x (tak ada gunanya tombol counter).
 */
private fun routeUntukItem(kategoriId: String, itemId: String): String {
    val jumlah = ZikirData.item(kategoriId, itemId)?.jumlah
    val punyaCounter = jumlah != null && jumlah > 1
    return if (punyaCounter) "counter/$kategoriId/$itemId" else "detail/$kategoriId/$itemId"
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        aturFullscreen()

        val settingsRepository = SettingsRepository(applicationContext)

        setContent {
            val settings by settingsRepository.settingsFlow.collectAsStateWithLifecycle(
                initialValue = SettingsState(),
            )
            val scope = rememberCoroutineScope()
            val navController = rememberNavController()

            // Tema diatur di aplikasi, bukan ikut sistem: ikon bilah sistem harus mengikuti pilihan itu.
            SideEffect {
                WindowInsetsControllerCompat(window, window.decorView).apply {
                    isAppearanceLightStatusBars = !settings.darkTheme
                    isAppearanceLightNavigationBars = !settings.darkTheme
                }
            }
            ZikirTheme(darkTheme = settings.darkTheme) {
                CompositionLocalProvider(
                    LocalDensity provides Density(
                        density = LocalDensity.current.density,
                        fontScale = settings.fontScale,
                    ),
                ) {
                    Surface(
                        modifier = Modifier.fillMaxSize(),
                        color = MaterialTheme.colorScheme.background,
                    ) {
                        NavHost(
                            navController = navController,
                            startDestination = "splash",
                            // Instan tanpa animasi antar halaman.
                            enterTransition = { EnterTransition.None },
                            exitTransition = { ExitTransition.None },
                            popEnterTransition = { EnterTransition.None },
                            popExitTransition = { ExitTransition.None },
                        ) {
                            composable("splash") {
                                SplashScreen(
                                    onFinished = {
                                        navController.navigate("beranda") {
                                            popUpTo("splash") { inclusive = true }
                                        }
                                    },
                                )
                            }
                            composable("beranda") {
                                BerandaScreen(
                                    onGolonganClick = { golonganId ->
                                        navController.navigate("jenis/$golonganId")
                                    },
                                    onSettingsClick = { navController.navigate("settings") },
                                )
                            }
                            composable("jenis/{golonganId}") { backStackEntry ->
                                val golonganId = backStackEntry.arguments?.getString("golonganId")
                                    ?: return@composable
                                JenisZikirScreen(
                                    golonganId = golonganId,
                                    onKategoriClick = { kategoriId ->
                                        navController.navigate("daftar/$kategoriId")
                                    },
                                    onBack = { navController.popBackStack() },
                                    onSettingsClick = { navController.navigate("settings") },
                                )
                            }
                            composable("daftar/{kategoriId}") { backStackEntry ->
                                val kategoriId = backStackEntry.arguments?.getString("kategoriId")
                                    ?: return@composable
                                DaftarZikirScreen(
                                    kategoriId = kategoriId,
                                    onItemClick = { catId, itemId ->
                                        navController.navigate(routeUntukItem(catId, itemId))
                                    },
                                    onBack = { navController.popBackStack() },
                                    onSettingsClick = { navController.navigate("settings") },
                                )
                            }
                            composable("detail/{kategoriId}/{itemId}") { backStackEntry ->
                                val kategoriId = backStackEntry.arguments?.getString("kategoriId")
                                    ?: return@composable
                                val itemId = backStackEntry.arguments?.getString("itemId")
                                    ?: return@composable
                                val prevItem = ZikirData.prevItem(kategoriId, itemId)
                                val nextItem = ZikirData.nextItem(kategoriId, itemId)
                                DetailZikirScreen(
                                    kategoriId = kategoriId,
                                    itemId = itemId,
                                    settings = settings,
                                    onBack = {
                                        navController.popBackStack(route = "daftar/$kategoriId", inclusive = false)
                                    },
                                    onSettingsClick = { navController.navigate("settings") },
                                    onPrev = prevItem?.let {
                                        { navController.navigate(routeUntukItem(kategoriId, it.id)) }
                                    },
                                    onNext = nextItem?.let {
                                        { navController.navigate(routeUntukItem(kategoriId, it.id)) }
                                    },
                                    onFinish = if (nextItem == null) {
                                        { selesaikanKategori(navController, kategoriId) }
                                    } else {
                                        null
                                    },
                                )
                            }
                            composable("counter/{kategoriId}/{itemId}") { backStackEntry ->
                                val kategoriId = backStackEntry.arguments?.getString("kategoriId")
                                    ?: return@composable
                                val itemId = backStackEntry.arguments?.getString("itemId")
                                    ?: return@composable
                                val prevItem = ZikirData.prevItem(kategoriId, itemId)
                                val nextItem = ZikirData.nextItem(kategoriId, itemId)
                                DetailCounterScreen(
                                    kategoriId = kategoriId,
                                    itemId = itemId,
                                    settings = settings,
                                    onBack = {
                                        navController.popBackStack(route = "daftar/$kategoriId", inclusive = false)
                                    },
                                    onSettingsClick = { navController.navigate("settings") },
                                    onPrev = prevItem?.let {
                                        { navController.navigate(routeUntukItem(kategoriId, it.id)) }
                                    },
                                    onNext = nextItem?.let {
                                        { navController.navigate(routeUntukItem(kategoriId, it.id)) }
                                    },
                                    onFinish = if (nextItem == null) {
                                        { selesaikanKategori(navController, kategoriId) }
                                    } else {
                                        null
                                    },
                                )
                            }
                            composable("settings") {
                                SettingsScreen(
                                    settings = settings,
                                    onFontScaleChange = { scale ->
                                        scope.launch { settingsRepository.setFontScale(scale) }
                                    },
                                    onShowArabChange = { show ->
                                        scope.launch { settingsRepository.setShowArab(show) }
                                    },
                                    onShowLatinChange = { show ->
                                        scope.launch { settingsRepository.setShowLatin(show) }
                                    },
                                    onShowIndoChange = { show ->
                                        scope.launch { settingsRepository.setShowIndo(show) }
                                    },
                                    onDarkThemeChange = { enabled ->
                                        scope.launch { settingsRepository.setDarkTheme(enabled) }
                                    },
                                    onSoundVolumeChange = { volume ->
                                        scope.launch { settingsRepository.setSoundVolume(volume) }
                                    },
                                    onSoundMutedChange = { muted ->
                                        scope.launch { settingsRepository.setSoundMuted(muted) }
                                    },
                                    onButtonScaleChange = { scale ->
                                        scope.launch { settingsRepository.setButtonScale(scale) }
                                    },
                                    onBack = { navController.popBackStack() },
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    /** Tombol Selesai: toast nama kategori lalu kembali ke beranda, bersihkan seluruh stack di atasnya. */
    private fun selesaikanKategori(navController: androidx.navigation.NavController, kategoriId: String) {
        val namaKategori = ZikirData.kategori(kategoriId)?.nama ?: ""
        Toast.makeText(this, "$namaKategori telah selesai, kembali ke beranda", Toast.LENGTH_LONG).show()
        navController.navigate("beranda") {
            popUpTo("beranda") { inclusive = true }
        }
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (hasFocus) aturFullscreen()
    }

    /** Sembunyikan status bar (notifikasi) - tanpa mengubah tombol navigasi sistem. */
    private fun aturFullscreen() {
        WindowCompat.setDecorFitsSystemWindows(window, false)
        // Android 15+ sudah begini sendiri; di versi lama tanpa ini ada pita hitam di takik kamera dan bilah navigasi.
        @Suppress("DEPRECATION")
        window.statusBarColor = Color.TRANSPARENT
        @Suppress("DEPRECATION")
        window.navigationBarColor = Color.TRANSPARENT
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            window.attributes = window.attributes.apply {
                layoutInDisplayCutoutMode =
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_ALWAYS
                    else WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES
            }
        }
        val controller = WindowInsetsControllerCompat(window, window.decorView)
        controller.hide(WindowInsetsCompat.Type.statusBars())
        controller.systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
    }
}
