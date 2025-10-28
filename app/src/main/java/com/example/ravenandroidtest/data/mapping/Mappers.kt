package com.example.ravenandroidtest.data.mapping
import com.example.ravenandroidtest.data.local.NewsArticleEntity
import com.example.ravenandroidtest.data.model.Article
import com.example.ravenandroidtest.domain.model.NewsArticle

fun Article.toEntity(): NewsArticleEntity = NewsArticleEntity(
    id = objectID,
    title = displayTitle,
    url = displayUrl,
    author = author,
    createdAt = createdAt
)

fun NewsArticleEntity.toDomain(): NewsArticle = NewsArticle(
    id = id,
    title = title,
    url = url,
    author = author,
    createdAt = createdAt
)