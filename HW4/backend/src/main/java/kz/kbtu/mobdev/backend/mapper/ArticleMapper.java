package kz.kbtu.mobdev.backend.mapper;

import kz.kbtu.mobdev.backend.dto.ArticleDetailsDto;
import kz.kbtu.mobdev.backend.dto.SaveArticleDto;
import kz.kbtu.mobdev.backend.entity.Article;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ArticleMapper {
    @Mapping(source = "title", target = "heading")
    @Mapping(source = "author", target = "creator")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "views", ignore = true)
    Article toEntity(SaveArticleDto dto);

    @Mapping(source = "heading", target = "title")
    @Mapping(source = "creator", target = "author")
    ArticleDetailsDto toDto(Article article);

    List<ArticleDetailsDto> toDtoList(List<Article> articles);
}
