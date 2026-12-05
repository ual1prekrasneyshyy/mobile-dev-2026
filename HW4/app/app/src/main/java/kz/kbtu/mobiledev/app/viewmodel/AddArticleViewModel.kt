package kz.kbtu.mobiledev.app.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kz.kbtu.mobiledev.app.model.dto.ArticleDetailsDto
import kz.kbtu.mobiledev.app.model.dto.SaveArticleDto
import kz.kbtu.mobiledev.app.model.repository.ArticleRepository

sealed interface AddArticleUIState {
    data class Ready(
        val dto: SaveArticleDto = SaveArticleDto(),
        val isInputValid: Boolean = false
    ): AddArticleUIState
    data class Success(val newArticleId: Int): AddArticleUIState
    object Error: AddArticleUIState
}

class AddArticleViewModel(
    private val articleRepository: ArticleRepository
) : ViewModel() {
    var uiState: AddArticleUIState by mutableStateOf(AddArticleUIState.Ready())
        private set

    fun updateUiState(dto: SaveArticleDto) {
        uiState =
            AddArticleUIState.Ready(dto = dto, isInputValid = validate(dto))
    }

    fun validate(dto: SaveArticleDto): Boolean {
        var isValid = with(dto) {
            title.isNotBlank() && content.isNotBlank() && author.isNotBlank()
        }

        if(!isValid)
            return false

        viewModelScope.launch {
            try {
                val checkUniqueness = articleRepository.checkTitleUniqueness(dto.title)
                isValid = checkUniqueness == "Title is unique"
            } catch (e: Exception) {
                isValid = false
            }
        }

        return isValid
    }

    fun save() {
        if(uiState is AddArticleUIState.Ready) {
            val state = uiState as AddArticleUIState.Ready
            if(validate(state.dto)) {
                viewModelScope.launch {
                    try {
                        val newArticle = articleRepository.insertArticle(state.dto)
                        uiState = AddArticleUIState.Success(newArticle.id)
                    } catch (e: Exception) {
                        uiState = AddArticleUIState.Error
                    }
                }
            }
        }
    }
}
