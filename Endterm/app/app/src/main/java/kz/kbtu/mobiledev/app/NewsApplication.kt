package kz.kbtu.mobiledev.app

import android.app.Application
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.mapLatest
import kotlinx.coroutines.flow.stateIn
import kz.kbtu.mobiledev.app.model.di.MyAppContainer
import kz.kbtu.mobiledev.app.model.repository.ArticleRepository
import kz.kbtu.mobiledev.app.model.repository.AuthRepository
import kz.kbtu.mobiledev.app.model.repository.CommentRepository

class NewsApplication: Application() {
    lateinit var articleRepository: ArticleRepository
    lateinit var commentRepository: CommentRepository
    lateinit var authRepository: AuthRepository
    lateinit var setToken: (token: String) -> Unit
    lateinit var isAuthenticated: StateFlow<Boolean>

    private val applicationScope = CoroutineScope(SupervisorJob() + Dispatchers.Default)


    override fun onCreate() {
        super.onCreate()
        val container = MyAppContainer(this)
        articleRepository = container.articleRepository
        commentRepository = container.commentRepository
        authRepository = container.authRepository
        setToken = { container.setToken(it) }
        isAuthenticated = container.tokenState.mapLatest { it != "" }.stateIn(scope = applicationScope, started = SharingStarted.Eagerly, initialValue = container.tokenState.value.isNotEmpty())
    }
}