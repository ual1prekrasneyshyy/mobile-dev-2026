package kz.kbtu.mobiledev.app.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kz.kbtu.mobiledev.app.model.dto.ArticleDetailsDto
import kz.kbtu.mobiledev.app.model.entity.Comment
import kz.kbtu.mobiledev.app.model.repository.ArticleRepository
import kz.kbtu.mobiledev.app.model.repository.CommentRepository
import retrofit2.HttpException
import java.io.IOException

sealed interface ArticleDetailsUiState {
    data class Success(
        val articleDetails: ArticleDetailsDto = ArticleDetailsDto(),
    ): ArticleDetailsUiState
    object Error: ArticleDetailsUiState
    object Loading: ArticleDetailsUiState
    object Removed: ArticleDetailsUiState
}

class ArticleDetailsViewModel(
    savedStateHandle: SavedStateHandle,
    private val articleRepository: ArticleRepository,
    val isAuthenticated: StateFlow<Boolean>
) : ViewModel() {
    private val articleId: Int = checkNotNull(savedStateHandle["id"])

    var uiState: ArticleDetailsUiState by mutableStateOf(ArticleDetailsUiState.Loading)
        private set

    init {
        viewModelScope.launch {
            uiState = ArticleDetailsUiState.Loading
            uiState = try {
                ArticleDetailsUiState.Success(
                    articleDetails = articleRepository.getArticleById(articleId)!!,
                )
            } catch (e: IOException) {
                ArticleDetailsUiState.Error
            } catch (e: HttpException) {
                ArticleDetailsUiState.Error
            }
        }
    }

    fun deleteArticle() {
        viewModelScope.launch {
            try {
                articleRepository.deleteArticle(articleId)
                uiState = ArticleDetailsUiState.Removed
            } catch (e: Exception) {
                uiState = ArticleDetailsUiState.Error
            }
        }
    }
}