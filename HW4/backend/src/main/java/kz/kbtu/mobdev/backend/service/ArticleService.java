package kz.kbtu.mobdev.backend.service;

import kz.kbtu.mobdev.backend.dto.ArticleDetailsDto;
import kz.kbtu.mobdev.backend.dto.SaveArticleDto;

import java.util.List;

public interface ArticleService {
    List<ArticleDetailsDto> getAllArticles();
    List<ArticleDetailsDto> getArticlesByTitleKey(String ttlKey);
    ArticleDetailsDto getArticleById(int id);
    ArticleDetailsDto addArticle(SaveArticleDto dto);
    ArticleDetailsDto updateArticle(int id, SaveArticleDto dto);
    boolean deleteArticle(int id);
    boolean isArticleTitleUnique(String ttl);
}
