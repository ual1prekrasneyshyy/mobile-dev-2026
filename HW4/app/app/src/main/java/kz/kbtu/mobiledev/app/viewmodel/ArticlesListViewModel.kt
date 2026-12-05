package kz.kbtu.mobiledev.app.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.launch
import kz.kbtu.mobiledev.app.model.dto.ArticleDetailsDto
import kz.kbtu.mobiledev.app.model.repository.ArticleRepository
import retrofit2.HttpException
import java.io.IOException
import kotlin.collections.listOf

sealed interface ArticleListUiState {
    data class Success(val articleList: List<ArticleDetailsDto> = listOf()): ArticleListUiState
    object Error: ArticleListUiState
    object Loading: ArticleListUiState
}

class ArticlesListViewModel(private val articleRepository: ArticleRepository) : ViewModel() {
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    var uiState: ArticleListUiState by mutableStateOf(ArticleListUiState.Loading)
        private set

    init {
        viewModelScope.launch {
            uiState = ArticleListUiState.Loading
            uiState = try {
                ArticleListUiState.Success(articleRepository.getAllArticles())
            } catch (e: IOException) {
                ArticleListUiState.Error
            } catch (e: HttpException) {
                ArticleListUiState.Error
            }
        }
    }

    fun updateSearchQuery(value: String) {
        _searchQuery.value = value

        viewModelScope.launch {
            uiState = ArticleListUiState.Loading
            uiState = try {
                ArticleListUiState.Success(articleRepository.getAllArticlesByTitle(value))
            } catch (e: IOException) {
                ArticleListUiState.Error
            } catch (e: HttpException) {
                ArticleListUiState.Error
            }
        }
    }
}