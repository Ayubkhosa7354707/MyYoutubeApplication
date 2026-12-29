package com.ayub.khosa.myyoutubeapplication.vediodetail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.ayub.khosa.myyoutubeapplication.utils.PrintLogs
import com.ayub.khosa.myyoutubeapplication.vediodetail.youtubevideoresponcescreen.YoutubeVideoResponceScreen


@Composable
fun VideoDetailScreen(viewModel: VideoDetailScreenViewModel = hiltViewModel(), modifier: Modifier) {


    val uiState by viewModel.uiState.collectAsState()
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Video Detail Screen ",
            fontSize = 30.sp,
            fontFamily = FontFamily.SansSerif,
            color = Color.Blue,
            style = MaterialTheme.typography.titleMedium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Button(onClick = {

                viewModel.fetchVideo("n8W_dJubObA")
            }) {
                Text("Test")
            }
        }
        if (uiState.youtubeVideoResponse != null) {
            YoutubeVideoResponceScreen(
                youtubeVideoResponse = uiState.youtubeVideoResponse!!,
                modifier = modifier
            )
        }


    }

}