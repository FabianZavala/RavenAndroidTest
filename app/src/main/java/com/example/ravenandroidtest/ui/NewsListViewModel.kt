package com.example.ravenandroidtest.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ravenandroidtest.domain.model.NewsArticle
import com.example.ravenandroidtest.domain.usecase.DeleteArticleUseCase
import com.example.ravenandroidtest.domain.usecase.GetLocalArticlesUseCase
import com.example.ravenandroidtest.domain.usecase.UpdateArticlesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class NewsUiState(
    val articles: List<NewsArticle> = emptyList(),
    val isRefreshing: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class NewsListViewModel @Inject constructor(
    private val getLocalUseCase: GetLocalArticlesUseCase,
    private val refreshUseCase: UpdateArticlesUseCase,
    private val deleteUseCase: DeleteArticleUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(NewsUiState())
    val uiState: StateFlow<NewsUiState> = _uiState

    init {
        Log.e("FABIAN", "ENTREEE")
        viewModelScope.launch {
            getLocalUseCase().collect { articles ->
                Log.e("FABIAN2", articles.toString())
                _uiState.update { it.copy(articles = articles) }
            }
        }

        viewModelScope.launch {
            refresh()
        }
    }

    fun refresh() {
        viewModelScope.launch {
            _uiState.update { it.copy(isRefreshing = true, error = null) }
            try {
                Log.e("FABIAN3", "ENTREEE")
                refreshUseCase()
            } catch (e: Exception) {
                _uiState.update { it.copy(error = e.message) }
            } finally {
                _uiState.update { it.copy(isRefreshing = false) }
            }
        }
    }

    fun deleteArticle(id: String) {
        viewModelScope.launch {
            try {
                deleteUseCase(id)
            } catch (e: Exception) {
                _uiState.update { it.copy(error = e.message) }
            }
        }
    }
}