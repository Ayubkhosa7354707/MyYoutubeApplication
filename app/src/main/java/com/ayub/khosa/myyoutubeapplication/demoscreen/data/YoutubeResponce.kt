package com.ayub.khosa.myyoutubeapplication.demoscreen.data

import kotlinx.serialization.Serializable


@Serializable
data class YoutubeResponce(
    val etag: String,
    val items: List<Item>,
    val kind: String,
    val nextPageToken: String,
    val pageInfo: PageInfo,
    val regionCode: String
)