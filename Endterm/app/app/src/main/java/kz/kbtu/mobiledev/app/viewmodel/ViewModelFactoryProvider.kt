package kz.kbtu.mobiledev.app.viewmodel

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import kz.kbtu.mobiledev.app.NewsApplication
import kz.kbtu.mobiledev.app.model.repository.AuthRepository

object ViewModelFactoryProvider {
    val Factory = viewModelFactory {
        initializer {
            ArticlesListViewModel(newsApplication().articleRepository)
        }
        initializer {
            AddArticleViewModel(newsApplication().articleRepository)
        }
        initializer {
            ArticleDetailsViewModel(this.createSavedStateHandle(), newsApplication().articleRepository, newsApplication().isAuthenticated)
        }
        initializer {
            UpdateArticleViewModel(this.createSavedStateHandle(), newsApplication().articleRepository)
        }
        initializer {
            CommentViewModel(this.createSavedStateHandle(), newsApplication().commentRepository, newsApplication().isAuthenticated)
        }
        initializer {
            AddCommentViewModel(this.createSavedStateHandle(), newsApplication().commentRepository)
        }
        initializer {
            LoginViewModel(newsApplication().authRepository, { newsApplication().setToken(it) })
        }
        initializer {
            AuthHeaderViewModel(newsApplication().isAuthenticated, { newsApplication().setToken("") })
        }
    }
}

fun CreationExtras.newsApplication(): NewsApplication =
    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY]) as NewsApplication