package com.ayub.khosa.myyoutubeapplication.demoscreen.data

import kotlinx.serialization.Serializable

@Serializable
data class Item(
    val etag: String,
    val id: Id,
    val kind: String
)