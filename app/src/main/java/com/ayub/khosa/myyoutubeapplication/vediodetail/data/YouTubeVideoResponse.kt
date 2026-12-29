package com.ayub.khosa.myyoutubeapplication.vediodetail.data


data class YouTubeVideoResponse(
    val items: List<VideoItem>? = null
)

data class VideoItem(
    val id: String? = null,
    val snippet: Snippet? = null,
    val statistics: Statistics? = null
)

data class Snippet(
    val title: String? = null,
    val description: String? = null,
    val channelTitle: String? = null,
    val publishedAt: String? = null,
    val thumbnails: Thumbnails? = null
)

data class Thumbnails(
    val high: ThumbnailDetail? = null,
    val medium: ThumbnailDetail? = null
)

data class ThumbnailDetail(
    val url: String? = null
)

data class Statistics(
    val viewCount: String? = null,
    val likeCount: String? = null
)