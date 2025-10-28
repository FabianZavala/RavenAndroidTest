package com.example.ravenandroidtest.data.repository

import com.example.ravenandroidtest.data.local.DeletedArticleDao
import com.example.ravenandroidtest.data.local.DeletedArticleEntity
import com.example.ravenandroidtest.data.local.NewsArticleDao
import com.example.ravenandroidtest.data.mapping.toDomain
import com.example.ravenandroidtest.data.mapping.toEntity
import com.example.ravenandroidtest.data.remote.ApiService
import com.example.ravenandroidtest.domain.model.NewsArticle
import com.example.ravenandroidtest.domain.repository.ArticlesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import javax.inject.Inject

class ArticlesRepositoryImpl @Inject constructor(
    private val api: ApiService,
    private val newsDao: NewsArticleDao,
    private val deletedDao: DeletedArticleDao
) : ArticlesRepository {

    override fun getLocalArticles(): Flow<List<NewsArticle>> {
        return newsDao.getAll()
            .combine(deletedDao.getDeletedIds()) { articles, deletedIds ->
                val setDeletedIds = deletedIds.toSet()
                articles.filterNot { it.id in setDeletedIds }.map { it.toDomain() }
            }
    }

    override suspend fun getRemoteAndLocal() {
            val remoteResponse = api.searchByDate()
            val entities = remoteResponse.hits.map { it.toEntity() }
            val deletedIds = deletedDao.getDeletedIdsOnce().toSet()
            val articlesFiltered = entities.filterNot { it.id in deletedIds }
            newsDao.insertAll(articlesFiltered)
    }

    override suspend fun deleteArticle(id: String) {
            deletedDao.insert(DeletedArticleEntity(id))
            newsDao.deleteById(id)
    }
}