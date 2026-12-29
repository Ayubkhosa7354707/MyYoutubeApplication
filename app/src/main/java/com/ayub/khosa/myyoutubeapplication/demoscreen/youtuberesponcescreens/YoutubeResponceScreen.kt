package com.ayub.khosa.myyoutubeapplication.demoscreen.youtuberesponcescreens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ayub.khosa.myyoutubeapplication.demoscreen.data.YoutubeResponce
import com.ayub.khosa.myyoutubeapplication.demoscreen.youtuberesponcescreens.player.YouTubePlayerComposable
import com.ayub.khosa.myyoutubeapplication.utils.PrintLogs

@Composable
fun YoutubeResponceScreen(youtubeResponce: YoutubeResponce, modifier: Modifier) {


    var videoId by remember { mutableStateOf("") }
    var curentVideoId by remember { mutableStateOf("") }

    LaunchedEffect(videoId) {
        curentVideoId =videoId
    }

    if (curentVideoId.isNotBlank()) {
        PrintLogs.printInfo("curentVideoId "+curentVideoId)
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            YouTubePlayerComposable(curentVideoId)
        }
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "etag " + youtubeResponce.etag,
                fontSize = 30.sp,
                fontFamily = FontFamily.SansSerif,
                color = Color.Blue,
                style = MaterialTheme.typography.titleMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.width(8.dp))
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            var itemslist = youtubeResponce.items

            if (itemslist.size > 0) {

                ItemListScreen(
                    items = itemslist,
                    onUserClick = { user ->
                        videoId = user.id.videoId
                    },
                    modifier = modifier
                )


            } else {
                Text(text = "No itemslist data")
            }

        }


    }

}