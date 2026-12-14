package kz.kbtu.mobiledev.app.model.di

import kz.kbtu.mobiledev.app.model.repository.ArticleRepository
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit


interface AppContainer {
    val articleRepository: ArticleRepository
}

class MyAppContainer: AppContainer {
    private val baseUrl = "https://ual1.pythonanywhere.com/"

    private val client = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(15, TimeUnit.SECONDS)
        .build()

    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(baseUrl)
        .client(client)
        .addConverterFactory(
            GsonConverterFactory.create()
        )
        .build()

    override val articleRepository: ArticleRepository by lazy {
        retrofit.create(ArticleRepository::class.java)
    }
}

