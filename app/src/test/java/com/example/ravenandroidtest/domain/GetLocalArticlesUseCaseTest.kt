package com.example.ravenandroidtest.domain

import app.cash.turbine.test
import com.example.ravenandroidtest.domain.model.NewsArticle
import com.example.ravenandroidtest.domain.repository.ArticlesRepository
import com.example.ravenandroidtest.domain.usecase.GetLocalArticlesUseCase
import io.mockk.every
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Before
import kotlin.test.Test

class GetLocalArticlesUseCaseTest {

    private val repository = mockk<ArticlesRepository>()
    private lateinit var useCase: GetLocalArticlesUseCase

    @Before
    fun setup() {
        useCase = GetLocalArticlesUseCase(repository)
    }

    @Test
    fun `invoke returns articles from repository`() = runTest {
        val articles = listOf(
            NewsArticle("1", "Title1", "url1", "author1", "2025-01-01"),
            NewsArticle("2", "Title2", "url2", "author2", "2025-01-02")
        )

        every { repository.getLocalArticles() } returns flowOf(articles)

        useCase().test {
            val emission = awaitItem()
            assertEquals(2, emission.size)
            assertEquals("Title1", emission[0].title)
            assertEquals("Title2", emission[1].title)
            cancelAndConsumeRemainingEvents()
        }
    }
}