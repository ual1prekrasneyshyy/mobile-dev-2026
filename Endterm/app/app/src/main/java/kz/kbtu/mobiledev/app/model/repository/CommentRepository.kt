package kz.kbtu.mobiledev.app.model.repository

import kotlinx.coroutines.flow.Flow
import kz.kbtu.mobiledev.app.model.entity.Comment

interface CommentRepository {
    fun getAllCommentFlow(articleId: Int): Flow<List<Comment>>
    suspend fun insertComment(comment: Comment)
    suspend fun updateComment(comment: Comment)
    suspend fun deleteComment(comment: Comment)
}