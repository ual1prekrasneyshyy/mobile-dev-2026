package kz.kbtu.mobdev.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ArticleDetailsDto {
    private int id;
    private String title;
    private String content;
    private String author;
    private int views;
}
