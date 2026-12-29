package com.ayub.khosa.myyoutubeapplication.vediodetail.youtubevideoresponcescreen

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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ayub.khosa.myyoutubeapplication.vediodetail.data.VideoItem
import com.ayub.khosa.myyoutubeapplication.vediodetail.data.YouTubeVideoResponse

@Composable
fun YoutubeVideoResponceScreen(
    youtubeVideoResponse: YouTubeVideoResponse,
    modifier: Modifier,
) {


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
                text = "items.size " + youtubeVideoResponse.items?.size,
                fontSize = 20.sp,
                fontFamily = FontFamily.SansSerif,
                color = Color.Blue,
                style = MaterialTheme.typography.titleMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
            Spacer(modifier = Modifier.width(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {



            if (youtubeVideoResponse.items != null) {
                ListVideoItemScreen(
                    tasks = youtubeVideoResponse.items,
                    modifier = modifier
                )
            }else{
                Text(text = "No itemslist data")
            }
        }


    }

}