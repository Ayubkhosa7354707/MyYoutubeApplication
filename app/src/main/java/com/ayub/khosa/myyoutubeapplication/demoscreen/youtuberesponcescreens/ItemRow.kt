package com.ayub.khosa.myyoutubeapplication.demoscreen.youtuberesponcescreens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil3.compose.AsyncImage
import com.ayub.khosa.myyoutubeapplication.demoscreen.VedioidandVedioItem
import com.ayub.khosa.myyoutubeapplication.vediodetail.VideoDetailScreenViewModel

@Composable
fun ItemRow(userImage: VedioidandVedioItem, onClick: () -> Unit) {

    val videoId = userImage.vedioid
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {

        Column(modifier = Modifier.padding(16.dp)) {


            Text(
                text = "Title : " + userImage.vedioItem?.snippet?.title,
                style = MaterialTheme.typography.titleMedium
            )
            AsyncImage(
                model = userImage.vedioItem?.snippet?.thumbnails?.high?.url,
                contentScale = ContentScale.Crop,
                contentDescription = "User avatar",
                modifier = Modifier.size(80.dp)
            )
            Text(
                text = "channelTitle : " + userImage.vedioItem?.snippet?.channelTitle,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = "publishedAt : " + userImage.vedioItem?.snippet?.publishedAt,
                style = MaterialTheme.typography.titleMedium
            )



        }
    }
}
