package kz.kbtu.mobiledev.app.model.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.Query
import androidx.room3.Update
import kotlinx.coroutines.flow.Flow
import kz.kbtu.mobiledev.app.model.entity.Comment

@Dao
interface CommentDao {
    @Query("SELECT * FROM Comment WHERE article_id = :articleId")
    fun getAll(articleId: Int): Flow<List<Comment>>

    @Insert
    suspend fun insert(comment: Comment)

    @Update
    suspend fun update(comment: Comment)

    @Delete
    suspend fun delete(comment: Comment)
}