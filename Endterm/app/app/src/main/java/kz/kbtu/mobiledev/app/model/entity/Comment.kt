package kz.kbtu.mobiledev.app.model.entity

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity
data class Comment (
    @PrimaryKey val id: Int? = null,
    val text: String,
    @ColumnInfo(name = "article_id") val articleId: Int
)