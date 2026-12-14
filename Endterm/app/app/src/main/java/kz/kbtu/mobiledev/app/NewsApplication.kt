package kz.kbtu.mobiledev.app

import android.app.Application
import kz.kbtu.mobiledev.app.model.di.MyAppContainer
import kz.kbtu.mobiledev.app.model.repository.ArticleRepository

class NewsApplication: Application() {
    lateinit var articleRepository: ArticleRepository

    override fun onCreate() {
        super.onCreate()
        val container = MyAppContainer()
        articleRepository = container.articleRepository
    }
}