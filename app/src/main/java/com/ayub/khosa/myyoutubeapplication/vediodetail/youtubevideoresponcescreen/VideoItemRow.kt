package com.ayub.khosa.myyoutubeapplication.vediodetail.youtubevideoresponcescreen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.ayub.khosa.myyoutubeapplication.demoscreen.data.Item
import com.ayub.khosa.myyoutubeapplication.vediodetail.data.VideoItem


@Composable
fun VideoItemRow(userImage: VideoItem, ) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Description   : "+userImage.snippet?.title, style = MaterialTheme.typography.titleMedium)


            val thumbnailUrl = userImage.snippet?.thumbnails?.high?.url


            AsyncImage(
                model = thumbnailUrl,
                contentScale = ContentScale.Crop,
                contentDescription = "User avatar",
                modifier = Modifier.wrapContentSize()
            )




//            Text(text = "Description   : "+userImage.snippet?.description)
//            Text(text = "ChannelTitle  : "+userImage.snippet?.channelTitle)
//            Text(text = "PublishedAt   : "+userImage.snippet?.publishedAt)


        }
    }


}