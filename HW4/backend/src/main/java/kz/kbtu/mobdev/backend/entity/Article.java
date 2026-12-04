package kz.kbtu.mobdev.backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "articles")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Article {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "gen-article-id")
    @SequenceGenerator(name = "gen-article-id", sequenceName = "articles_id_seq", allocationSize = 1)
    private Integer id;

    @Column(unique = true, nullable = false)
    private String heading;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String content;

    @Column(nullable = false)
    private String creator;

    @Column(nullable = false)
    private int views = 0;

    public void addOneView() {
        views++;
    }
}
