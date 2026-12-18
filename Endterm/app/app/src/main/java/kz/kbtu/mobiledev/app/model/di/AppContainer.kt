package kz.kbtu.mobiledev.app.model.di

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import kotlinx.coroutines.flow.MutableStateFlow
import kz.kbtu.mobiledev.app.model.db.CommentDatabase
import kz.kbtu.mobiledev.app.model.repository.ArticleRepository
import kz.kbtu.mobiledev.app.model.repository.AuthRepository
import kz.kbtu.mobiledev.app.model.repository.CommentRepository
import kz.kbtu.mobiledev.app.model.repository.CommentRepositoryImpl
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit


interface AppContainer {
    val articleRepository: ArticleRepository
    val commentRepository: CommentRepository
    val authRepository: AuthRepository
}

class MyAppContainer(private val context: Context) : AppContainer {
    private val baseUrl = "https://ual1.pythonanywhere.com/"
    val tokenState = MutableStateFlow("")

    fun setToken(tkn: String) {
        tokenState.value = tkn
    }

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

    override val authRepository: AuthRepository by lazy {
        retrofit.create(AuthRepository::class.java)
    }

    override val commentRepository: CommentRepository by lazy {
        CommentRepositoryImpl(CommentDatabase.getDatabase(context).commentDao())
    }
}

