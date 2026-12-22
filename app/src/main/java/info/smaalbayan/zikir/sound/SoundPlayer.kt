package info.smaalbayan.zikir.sound

import android.content.Context
import android.media.AudioManager
import android.media.ToneGenerator
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import kotlin.math.roundToInt

private const val VIBRASI_PENDEK_MS = 35L
private const val VIBRASI_PANJANG_MS = 350L
private const val DURASI_NADA_PENDEK_MS = 50
private const val DURASI_NADA_SELESAI_MS = 300

/**
 * Umpan balik getar + suara untuk halaman detail counter.
 * Pakai ToneGenerator (nada bawaan sistem) supaya tidak perlu bundel file audio - tetap offline.
 */
class CounterFeedback(context: Context) {

    private val vibrator: Vibrator = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        val manager = context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as VibratorManager
        manager.defaultVibrator
    } else {
        @Suppress("DEPRECATION")
        context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
    }

    private var toneGenerator: ToneGenerator? = null
    private var toneGeneratorVolumePercent = -1

    /** Tiap tekan tombol counter: getar pendek + bunyi klik (kecuali sedang di-diamkan). */
    fun tekanCounter(volume: Float, muted: Boolean) {
        vibrate(VIBRASI_PENDEK_MS)
        if (!muted) {
            toneGeneratorUntuk(volume)?.startTone(ToneGenerator.TONE_PROP_BEEP, DURASI_NADA_PENDEK_MS)
        }
    }

    /** Saat hitungan mencapai nol atau minus: getar panjang + bunyi berbeda (kecuali sedang di-diamkan). */
    fun mencapaiNolAtauMinus(volume: Float, muted: Boolean) {
        vibrate(VIBRASI_PANJANG_MS)
        if (!muted) {
            toneGeneratorUntuk(volume)?.startTone(ToneGenerator.TONE_CDMA_CONFIRM, DURASI_NADA_SELESAI_MS)
        }
    }

    fun release() {
        toneGenerator?.release()
        toneGenerator = null
    }

    /** Null bila sistem kehabisan jalur audio; hitungan tetap jalan tanpa bunyi. */
    private fun toneGeneratorUntuk(volume: Float): ToneGenerator? {
        val volumePercent = (volume * 100f).roundToInt().coerceIn(0, 100)
        val existing = toneGenerator
        if (existing != null && volumePercent == toneGeneratorVolumePercent) {
            return existing
        }
        existing?.release()
        toneGenerator = null
        return runCatching { ToneGenerator(AudioManager.STREAM_MUSIC, volumePercent) }.getOrNull()?.also {
            toneGenerator = it
            toneGeneratorVolumePercent = volumePercent
        }
    }

    private fun vibrate(durationMs: Long) {
        vibrator.vibrate(VibrationEffect.createOneShot(durationMs, VibrationEffect.DEFAULT_AMPLITUDE))
    }
}
