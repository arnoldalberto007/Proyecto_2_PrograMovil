package com.example.proyecto_2_programovil

import android.content.Context
import android.media.MediaPlayer
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext

class ReproductorHimno(context: Context) {
    private var mediaPlayer: MediaPlayer? = null
    val isPlayingState = mutableStateOf(false)
    val isMutedState = mutableStateOf(false)

    val isPlaying: Boolean get() = isPlayingState.value
    val isMuted: Boolean get() = isMutedState.value

    init {
        try {
            val resId = context.resources.getIdentifier("himno_src", "raw", context.packageName)
            if (resId != 0) {
                mediaPlayer = MediaPlayer.create(context, resId)?.apply {
                    isLooping = true
                    setVolume(1.0f, 1.0f)
                    start()
                    isPlayingState.value = true
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun alternarMute() {
        try {
            if (mediaPlayer != null) {
                if (isMutedState.value) {
                    mediaPlayer?.setVolume(1.0f, 1.0f)
                    isMutedState.value = false
                } else {
                    mediaPlayer?.setVolume(0.0f, 0.0f)
                    isMutedState.value = true
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun liberar() {
        try {
            mediaPlayer?.stop()
            mediaPlayer?.release()
            mediaPlayer = null
            isPlayingState.value = false
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}

@Composable
fun rememberReproductorHimno(): ReproductorHimno {
    val context = LocalContext.current
    val reproductor = remember { ReproductorHimno(context) }

    DisposableEffect(Unit) {
        onDispose {
            reproductor.liberar()
        }
    }

    return reproductor
}
