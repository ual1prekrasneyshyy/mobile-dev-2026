package kz.kbtu.mobiledev.app.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kz.kbtu.mobiledev.app.model.entity.Comment
import kz.kbtu.mobiledev.app.model.repository.CommentRepository

data class CommentUiState (
    val commentList: List<Comment> = listOf(),
)

class CommentViewModel(
    savedStateHandle: SavedStateHandle,
    private val commentRepository: CommentRepository,
    val isAuthenticated: StateFlow<Boolean>
) : ViewModel() {
    private val articleId: Int = checkNotNull(savedStateHandle["id"])

    val uiState: StateFlow<CommentUiState> =
        commentRepository.getAllCommentFlow(articleId)
            .map { CommentUiState(it) }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000L),
                initialValue = CommentUiState()
            )

    fun deleteComment(comment: Comment) {
        viewModelScope.launch {
            commentRepository.deleteComment(comment)
        }
    }
}