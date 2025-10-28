package com.example.ravenandroidtest.ui

import com.example.ravenandroidtest.domain.model.NewsArticle
import com.example.ravenandroidtest.domain.usecase.DeleteArticleUseCase
import com.example.ravenandroidtest.domain.usecase.GetLocalArticlesUseCase
import com.example.ravenandroidtest.domain.usecase.UpdateArticlesUseCase
import io.mockk.Runs
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.just
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalCoroutinesApi::class)
class NewsListViewModelTest {

    private val getLocalUseCase: GetLocalArticlesUseCase = mockk()
    private val refreshUseCase: UpdateArticlesUseCase = mockk()
    private val deleteUseCase: DeleteArticleUseCase = mockk()

    private lateinit var viewModel: NewsListViewModel
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `init collects articles from getLocalUseCase`() = runTest {
        val articles = listOf(
            NewsArticle("1", "Title 1", "url1", "author1", "2025-01-01")
        )

        coEvery { getLocalUseCase() } returns flowOf(articles)
        coEvery { refreshUseCase() } just Runs

        viewModel = NewsListViewModel(getLocalUseCase, refreshUseCase, deleteUseCase)

        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(articles, viewModel.uiState.value.articles)
    }

    @Test
    fun `refresh sets isRefreshing true and false`() = runTest {
        val articles = emptyList<NewsArticle>()
        coEvery { getLocalUseCase() } returns flowOf(articles)
        coEvery { refreshUseCase() } just Runs

        viewModel = NewsListViewModel(getLocalUseCase, refreshUseCase, deleteUseCase)
        testDispatcher.scheduler.advanceUntilIdle()

        viewModel.refresh()
        testDispatcher.scheduler.advanceUntilIdle()

        val state = viewModel.uiState.value
        assertEquals(false, state.isRefreshing)
        assertEquals(null, state.error)
    }

    @Test
    fun `deleteArticle calls deleteUseCase and handles error`() = runTest {
        val articles = emptyList<NewsArticle>()
        coEvery { getLocalUseCase() } returns flowOf(articles)
        coEvery { refreshUseCase() } just Runs
        coEvery { deleteUseCase("1") } just Runs

        viewModel = NewsListViewModel(getLocalUseCase, refreshUseCase, deleteUseCase)
        testDispatcher.scheduler.advanceUntilIdle()

        viewModel.deleteArticle("1")
        testDispatcher.scheduler.advanceUntilIdle()

        coVerify { deleteUseCase("1") }
        assertEquals(null, viewModel.uiState.value.error)
    }

    @Test
    fun `deleteArticle sets error on exception`() = runTest {
        val articles = emptyList<NewsArticle>()
        coEvery { getLocalUseCase() } returns flowOf(articles)
        coEvery { refreshUseCase() } just Runs
        coEvery { deleteUseCase("1") } throws Exception("Delete failed")

        viewModel = NewsListViewModel(getLocalUseCase, refreshUseCase, deleteUseCase)
        testDispatcher.scheduler.advanceUntilIdle()

        viewModel.deleteArticle("1")
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals("Delete failed", viewModel.uiState.value.error)
    }
}
