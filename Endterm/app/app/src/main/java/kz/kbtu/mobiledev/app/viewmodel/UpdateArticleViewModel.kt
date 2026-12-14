package kz.kbtu.mobiledev.app.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import kz.kbtu.mobiledev.app.model.dto.SaveArticleDto
import kz.kbtu.mobiledev.app.model.dto.toSaveArticleDto
import kz.kbtu.mobiledev.app.model.repository.ArticleRepository
import retrofit2.HttpException
import java.io.IOException

sealed interface UpdateArticleUiState {
    data class Ready(
        val articleDto: SaveArticleDto = SaveArticleDto(),
        val isInputValid: Boolean = true
    ): UpdateArticleUiState
    data class Success(val articleId: Int): UpdateArticleUiState
    object Error: UpdateArticleUiState
    object Loading: UpdateArticleUiState
}

class UpdateArticleViewModel(
    savedStateHandle: SavedStateHandle,
    private val articleRepository: ArticleRepository,
) : ViewModel() {
    private val articleId: Int = checkNotNull(savedStateHandle["id"])

    var uiState: UpdateArticleUiState by mutableStateOf(UpdateArticleUiState.Loading)
        private set

    fun updateUiState(dto: SaveArticleDto) {
        uiState =
            UpdateArticleUiState.Ready(articleDto = dto, isInputValid = validate(dto))
    }

    init {
        viewModelScope.launch {
            uiState = UpdateArticleUiState.Loading
            uiState = try {
                UpdateArticleUiState.Ready(
                    articleDto = articleRepository.getArticleById(articleId)!!.toSaveArticleDto(),
                    isInputValid = true
                )
            } catch (e: IOException) {
                UpdateArticleUiState.Error
            } catch (e: HttpException) {
                UpdateArticleUiState.Error
            }
        }
    }

    fun validate(dto: SaveArticleDto): Boolean {
        return with(dto) {
            title.isNotBlank() && content.isNotBlank() && author.isNotBlank()
        }
    }

    fun save() {
        if(uiState is UpdateArticleUiState.Ready) {
            val state = uiState as UpdateArticleUiState.Ready
            if(validate(state.articleDto)) {
                viewModelScope.launch {
                    try {
                        articleRepository.updateArticle(articleId,state.articleDto)
                        uiState = UpdateArticleUiState.Success(articleId)
                    } catch (e: Exception) {
                        uiState = UpdateArticleUiState.Error
                    }
                }
            }
        }
    }
}
