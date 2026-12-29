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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil3.compose.AsyncImage
import coil3.compose.rememberAsyncImagePainter
import com.ayub.khosa.myyoutubeapplication.demoscreen.data.Item
import com.ayub.khosa.myyoutubeapplication.vediodetail.VideoDetailScreenViewModel
import com.ayub.khosa.myyoutubeapplication.vediodetail.youtubevideoresponcescreen.YoutubeVideoResponceScreen

@Composable
fun ItemRow(userImage: Item, onClick: () -> Unit) {

    val videoId = userImage.id.videoId
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {

        val viewModel: VideoDetailScreenViewModel = hiltViewModel()
        viewModel.fetchVideo(videoId)
        val uiState by viewModel.uiState.collectAsState()
        if (uiState.youtubeVideoResponse != null) {


            Column(modifier = Modifier.padding(16.dp)) {
                uiState.youtubeVideoResponse?.items?.get(0)?.snippet.let {snippet ->
                    snippet
                    snippet?.title?.let {
                        Text(
                            text = "Title : "+it,
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                    snippet?.thumbnails?.high?.url?.let {
                        AsyncImage(
                            model = it,
                            contentScale = ContentScale.Crop,
                            contentDescription = "User avatar",
                            modifier = Modifier.size(80.dp)
                        )
                    }


                    snippet?.publishedAt?.let {
                        Text(
                            text = "publishedAt : "+it,
                            style = MaterialTheme.typography.titleMedium
                        )
                    }

                }









            }
        }
    }
}
