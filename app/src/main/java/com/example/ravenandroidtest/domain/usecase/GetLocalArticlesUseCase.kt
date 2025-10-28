package com.example.ravenandroidtest.domain.usecase

import com.example.ravenandroidtest.domain.model.NewsArticle
import com.example.ravenandroidtest.domain.repository.ArticlesRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetLocalArticlesUseCase @Inject constructor(
    private val repository: ArticlesRepository
) {
    operator fun invoke(): Flow<List<NewsArticle>> = repository.getLocalArticles()
}