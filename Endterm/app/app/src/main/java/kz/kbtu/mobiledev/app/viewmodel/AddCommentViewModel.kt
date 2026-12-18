package kz.kbtu.mobiledev.app.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import kz.kbtu.mobiledev.app.model.entity.Comment
import kz.kbtu.mobiledev.app.model.repository.CommentRepository

data class AddCommentUiState(
    val text: String = ""
)

class AddCommentViewModel(
    savedStateHandle: SavedStateHandle,
    private val commentRepository: CommentRepository
) : ViewModel() {
    private val articleId: Int = checkNotNull(savedStateHandle["id"])

    var uiState by mutableStateOf(AddCommentUiState())
        private set

    fun updateUiState(comment: String) {
        uiState = AddCommentUiState(comment)
    }

    suspend fun addComment() {
        commentRepository.insertComment(Comment(text = uiState.text, articleId = articleId))
        updateUiState("")
    }
}