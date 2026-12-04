package kz.kbtu.mobdev.backend.service.impl;

import kz.kbtu.mobdev.backend.dto.ArticleDetailsDto;
import kz.kbtu.mobdev.backend.dto.SaveArticleDto;
import kz.kbtu.mobdev.backend.entity.Article;
import kz.kbtu.mobdev.backend.mapper.ArticleMapper;
import kz.kbtu.mobdev.backend.repository.ArticleRepository;
import kz.kbtu.mobdev.backend.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ArticleServiceImpl implements ArticleService {
    
    @Autowired
    private ArticleRepository articleRepository;
    
    @Autowired
    private ArticleMapper articleMapper;
    
    @Override
    public List<ArticleDetailsDto> getAllArticles() {
        List<Article> articles = articleRepository.findAll();
        return articleMapper.toDtoList(articles);
    }

    @Override
    public List<ArticleDetailsDto> getArticlesByTitleKey(String ttlKey) {
        List<Article> articles = articleRepository.findAllByTitle(ttlKey);
        return articleMapper.toDtoList(articles);
    }

    @Override
    public ArticleDetailsDto getArticleById(int id) {
        Optional<Article> checkArticleExistence = articleRepository.findById(id);
        if(checkArticleExistence.isEmpty()){
            return null;
        }
        
        Article articleBeforeRetrieval = checkArticleExistence.get();
        articleBeforeRetrieval.addOneView();

        Article article = articleRepository.save(articleBeforeRetrieval);
        return articleMapper.toDto(article);
    }

    @Override
    public ArticleDetailsDto addArticle(SaveArticleDto dto) {
        Article article = articleMapper.toEntity(dto);
        Article savedArticle = articleRepository.save(article);
        return articleMapper.toDto(savedArticle);
    }

    @Override
    public ArticleDetailsDto updateArticle(int id, SaveArticleDto dto) {
        Optional<Article> checkArticleExistence = articleRepository.findById(id);
        if(checkArticleExistence.isEmpty()){
            return null;
        }
        Article article = checkArticleExistence.get();
        
        article.setHeading(dto.getTitle());
        article.setContent(dto.getContent());
        article.setCreator(dto.getAuthor());
        
        Article savedArticle = articleRepository.save(article);
        return articleMapper.toDto(savedArticle);
    }

    @Override
    public boolean deleteArticle(int id) {
        Optional<Article> checkArticleExistence = articleRepository.findById(id);
        if(checkArticleExistence.isEmpty()){
            return false;
        }    
        
        articleRepository.deleteById(id);
        return true;
    }

    @Override
    public boolean isArticleTitleUnique(String ttl) {
        Optional<Article> checkArticleExistence = articleRepository.findOneByTitle(ttl);
        if(checkArticleExistence.isEmpty()){
            return true;
        }
        
        return false;
    }
}
