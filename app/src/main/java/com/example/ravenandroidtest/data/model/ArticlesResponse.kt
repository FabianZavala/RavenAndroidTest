package com.example.ravenandroidtest.data.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class ArticlesResponse(
    val hits: List<Article>
)

@JsonClass(generateAdapter = true)
data class Article(
    @Json(name = "objectID") val objectID: String,
    @Json(name = "title") val title: String?,
    @Json(name = "story_title") val storyTitle: String?,
    @Json(name = "url") val url: String?,
    @Json(name = "story_url") val storyUrl: String?,
    @Json(name = "author") val author: String?,
    @Json(name = "created_at") val createdAt: String?
) {
    val displayTitle: String
        get() = title ?: storyTitle ?: "no title"

    val displayUrl: String?
        get() = url ?: storyUrl
}