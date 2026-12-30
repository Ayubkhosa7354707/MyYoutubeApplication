package com.ayub.khosa.myyoutubeapplication.demoscreen.youtuberesponcescreens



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
import com.ayub.khosa.myyoutubeapplication.demoscreen.VedioidandVedioItem

@Composable
fun ItemListScreen(
    items: List<VedioidandVedioItem>,
    modifier: Modifier = Modifier,
    onUserClick: (VedioidandVedioItem) -> Unit
) {

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(1.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Optional header item
        item {
            Text(
                text = "Items Size "+items.size,
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }

        // Dynamic list items
        items(
            items = items,
            key = { user -> user.vedioid } // Keeps scroll position & animations intact
        ) { user ->
            ItemRow(
                userImage = user,
                onClick = { onUserClick(user) }
            )
        }
    }




}
