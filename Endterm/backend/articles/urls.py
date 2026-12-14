from django.urls import path
from . import views

urlpatterns = [
    path('list', views.article_list, name='article-list'),
    path('add', views.add_article, name='add-article'),
    path('view/<int:pk>', views.view_article, name='view-article'),
    path('update/<int:pk>', views.update_article, name='update-article'),
    path('delete/<int:pk>', views.delete_article, name='delete-article'),
]
