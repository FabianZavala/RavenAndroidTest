package com.example.ravenandroidtest.domain.repository

import com.example.ravenandroidtest.domain.model.NewsArticle
import kotlinx.coroutines.flow.Flow

interface ArticlesRepository {
    fun getLocalArticles(): Flow<List<NewsArticle>>
    suspend fun getRemoteAndLocal()
    suspend fun deleteArticle(id: String)
}