package com.ayub.khosa.myyoutubeapplication.demoscreen.youtuberesponcescreens.player



import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView


@Composable
fun YouTubePlayerComposable(
    videoId: String,
    modifier: Modifier = Modifier
) {
//    val context = LocalContext.current
    AndroidView(
        modifier = modifier,
        factory = {
            // Create the YouTubePlayerView
            var view = YouTubePlayerView(it)
            // Add a listener to control the player
            view.addYouTubePlayerListener(object : AbstractYouTubePlayerListener() {
                override fun onReady(youTubePlayer: YouTubePlayer) {
                    // Load the specified video
                    youTubePlayer.loadVideo(videoId, 0f)
                }
            })
            view
        },
        // Optional: Add an update callback if you need to respond to Compose state changes
        update = { view ->
            // Code to update the view if videoId changes, for example
        }
    )
}

