package com.example.ravenandroidtest.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "news_articles")
data class NewsArticleEntity(
    @PrimaryKey val id: String,
    val title: String?,
    val url: String?,
    val author: String?,
    val createdAt: String?
)