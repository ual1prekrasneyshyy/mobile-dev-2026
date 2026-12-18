package kz.kbtu.mobiledev.app.model.repository

import kotlinx.coroutines.flow.Flow
import kz.kbtu.mobiledev.app.model.dao.CommentDao
import kz.kbtu.mobiledev.app.model.entity.Comment

class CommentRepositoryImpl(private val commentDao: CommentDao) : CommentRepository {
    override fun getAllCommentFlow(articleId: Int): Flow<List<Comment>> = commentDao.getAll(articleId)

    override suspend fun insertComment(comment: Comment) = commentDao.insert(comment)

    override suspend fun updateComment(comment: Comment) = commentDao.update(comment)

    override suspend fun deleteComment(comment: Comment) = commentDao.delete(comment)
}