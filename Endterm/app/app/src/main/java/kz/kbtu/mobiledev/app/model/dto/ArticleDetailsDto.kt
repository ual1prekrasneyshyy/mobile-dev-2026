package kz.kbtu.mobiledev.app.model.dto

import kotlinx.serialization.Serializable

@Serializable
data class ArticleDetailsDto(
    val id: Int = 0,
    val title: String = "",
    val content: String = "",
    val author: String = "",
    val views: Int = 0,
)

@Serializable
data class SaveArticleDto(
    val title: String = "",
    val content: String = "",
    val author: String = "",
)

fun ArticleDetailsDto.toSaveArticleDto() = SaveArticleDto(title, content, author)

