package com.example.ravenandroidtest.domain.model

data class NewsArticle(
    val id: String,
    val title: String?,
    val url: String?,
    val author: String?,
    val createdAt: String?
)