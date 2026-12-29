package com.ayub.khosa.myyoutubeapplication.demoscreen.youtuberesponcescreens.player


import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier 
import androidx.compose.ui.viewinterop.AndroidView
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView
import androidx.compose.runtime.*
import androidx.lifecycle.compose.LocalLifecycleOwner


@Composable
fun YouTubePlayerComposable(
    videoId: String,
    autoPlay: Boolean = true,
    modifier: Modifier = Modifier,
) {
    val lifecycleOwner = LocalLifecycleOwner.current
    var youTubePlayer by remember { mutableStateOf<YouTubePlayer?>(null) }

    // Triggers whenever videoId changes after the player is already initialized
    LaunchedEffect(videoId, youTubePlayer) {
        youTubePlayer?.let { player ->
            if (autoPlay) {
                player.loadVideo(videoId, 0f)
            } else {
                player.cueVideo(videoId, 0f)
            }
        }
    }

    AndroidView(
        modifier = modifier,
        factory = { context ->
            YouTubePlayerView(context).apply {
                lifecycleOwner.lifecycle.addObserver(this)

                addYouTubePlayerListener(object : AbstractYouTubePlayerListener() {
                    override fun onReady(player: YouTubePlayer) {
                        youTubePlayer = player
                    }
                })
            }
        },
        onRelease = { view ->
            lifecycleOwner.lifecycle.removeObserver(view)
            view.release()
        }
    )
}
