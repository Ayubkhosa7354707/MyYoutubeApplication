package com.ayub.khosa.myyoutubeapplication.demoscreen.data

import kotlinx.serialization.Serializable

@Serializable
data class Id(
    val kind: String,
    val videoId: String
)