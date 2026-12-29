package com.ayub.khosa.myyoutubeapplication.vediodetail.youtubevideoresponcescreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ayub.khosa.myyoutubeapplication.utils.PrintLogs
import com.ayub.khosa.myyoutubeapplication.vediodetail.data.VideoItem


@Composable
fun ListVideoItemScreen(
    tasks: List<VideoItem>,
    modifier: Modifier = Modifier,
) {

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(1.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Optional header item
        item {
            Text(
                text = "Items Size "+tasks?.size,
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }


        // Dynamic list items
        items(
            items = tasks,
            key = { user -> user.id!! } // Keeps scroll position & animations intact
        ) { user ->
            VideoItemRow(
                userImage = user,
            )
        }





    }




}