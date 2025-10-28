@file:OptIn(ExperimentalCoroutinesApi::class)

package com.example.ravenandroidtest.data

import app.cash.turbine.test
import com.example.ravenandroidtest.data.local.DeletedArticleDao
import com.example.ravenandroidtest.data.local.NewsArticleDao
import com.example.ravenandroidtest.data.local.NewsArticleEntity
import com.example.ravenandroidtest.data.model.Article
import kotlinx.coroutines.ExperimentalCoroutinesApi
import com.example.ravenandroidtest.data.model.ArticlesResponse
import com.example.ravenandroidtest.data.remote.ApiService
import com.example.ravenandroidtest.data.repository.ArticlesRepositoryImpl
import io.mockk.Runs
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Before
import kotlin.test.Test

class ArticlesRepositoryTest {
    private val api = mockk<ApiService>()
    private val newsDao = mockk<NewsArticleDao>()
    private val deletedDao = mockk<DeletedArticleDao>()
    private lateinit var repository: ArticlesRepositoryImpl

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        repository = ArticlesRepositoryImpl(api, newsDao, deletedDao)
    }

    @Test
    fun `getLocalArticles filters deleted ids`() = runTest(testDispatcher) {
        val articleEntities = listOf(
            NewsArticleEntity("1", "Title1", "url1", "author1", "2025-01-01"),
            NewsArticleEntity("2", "Title2", "url2", "author2", "2025-01-02")
        )
        val deletedIds = listOf("1")

        every { newsDao.getAll() } returns flowOf(articleEntities)
        every { deletedDao.getDeletedIds() } returns flowOf(deletedIds)

        repository.getLocalArticles().test {
            val items = awaitItem()
            assertEquals(1, items.size)
            assertEquals("2", items.first().id)
            cancelAndConsumeRemainingEvents()
        }
    }

    @Test
    fun `getRemoteAndLocal fetches remote, filters deleted and inserts into DB`() = runTest(testDispatcher) {
        val articlesFromApi = listOf(
            Article(objectID = "1", title = "Title1", storyTitle = null, url = "url1", storyUrl = null, author = "author1", createdAt = "2025-01-01"),
            Article(objectID = "2", title = null, storyTitle = "StoryTitle2", url = null, storyUrl = "url2", author = "author2", createdAt = "2025-01-02")
        )
        val apiResponse = ArticlesResponse(hits = articlesFromApi)

        val deletedIds = listOf("1")

        coEvery { api.searchByDate() } returns apiResponse
        coEvery { deletedDao.getDeletedIdsOnce() } returns deletedIds
        coEvery { newsDao.insertAll(any()) } just Runs

        repository.getRemoteAndLocal()

        coVerify {
            newsDao.insertAll(match { it.size == 1 && it.first().id == "2" })
        }
    }

    @Test
    fun `deleteArticle inserts deleted entity and deletes from newsDao`() = runTest(testDispatcher) {
        coEvery { deletedDao.insert(any()) } just Runs
        coEvery { newsDao.deleteById(any()) } just Runs

        repository.deleteArticle("123")

        coVerify {
            deletedDao.insert(match { it.id == "123" })
            newsDao.deleteById("123")
        }
    }
}
