package com.ayub.khosa.myyoutubeapplication.demoscreen.data

import kotlinx.serialization.Serializable

@Serializable
data class PageInfo(
    val resultsPerPage: Int,
    val totalResults: Int
)