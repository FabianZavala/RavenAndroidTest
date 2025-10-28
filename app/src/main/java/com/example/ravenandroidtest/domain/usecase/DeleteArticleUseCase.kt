package com.example.ravenandroidtest.domain.usecase

import com.example.ravenandroidtest.domain.repository.ArticlesRepository
import javax.inject.Inject

class DeleteArticleUseCase @Inject constructor(
    private val repository: ArticlesRepository
) {
    suspend operator fun invoke(id: String) = repository.deleteArticle(id)
}