package kz.kbtu.mobiledev.app.model.repository

import kz.kbtu.mobiledev.app.model.dto.ArticleDetailsDto
import kz.kbtu.mobiledev.app.model.dto.SaveArticleDto
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface ArticleRepository {
    @GET("articles/list")
    suspend fun getAllArticles(): List<ArticleDetailsDto>

    @GET("articles/list")
    suspend fun getAllArticlesByTitle(@Query("ttl") title: String): List<ArticleDetailsDto>

    @GET("articles/view/{id}")
    suspend fun getArticleById(@Path("id") id: Int): ArticleDetailsDto?

    @POST("articles/add")
    suspend fun insertArticle(@Body article: SaveArticleDto): ArticleDetailsDto

    @PUT("articles/update/{id}")
    suspend fun updateArticle(@Path("id") id: Int, @Body article: SaveArticleDto): ArticleDetailsDto

    @DELETE("articles/delete/{id}")
    suspend fun deleteArticle(@Path("id") id: Int)

    @GET("articles/check-title-uniqueness/{title}")
    suspend fun checkTitleUniqueness(@Path("title") title: String): String
}