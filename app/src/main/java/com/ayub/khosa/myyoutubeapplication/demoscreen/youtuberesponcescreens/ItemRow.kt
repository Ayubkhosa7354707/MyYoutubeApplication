package com.ayub.khosa.myyoutubeapplication.demoscreen.youtuberesponcescreens

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import coil3.compose.rememberAsyncImagePainter
import com.ayub.khosa.myyoutubeapplication.demoscreen.data.Item

@Composable
fun ItemRow(userImage: Item, onClick: () -> Unit) {


    val videoId=userImage.id.videoId
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = userImage.etag, style = MaterialTheme.typography.titleMedium)


            val thumbnailUrl = "https://img.youtube.com/vi/$videoId/hqdefault.jpg"


            AsyncImage(
                model = thumbnailUrl,
                contentScale = ContentScale.Crop,
                contentDescription = "User avatar",
                modifier = Modifier.size(80.dp)
            )




            Text(text = "videoId  "+videoId)


        }
    }
}
