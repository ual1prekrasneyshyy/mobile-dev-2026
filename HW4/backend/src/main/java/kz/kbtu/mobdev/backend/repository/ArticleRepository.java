package kz.kbtu.mobdev.backend.repository;

import kz.kbtu.mobdev.backend.entity.Article;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
@Transactional
public interface ArticleRepository extends JpaRepository<Article, Integer> {
    @Query("SELECT a FROM Article a WHERE LOWER(a.heading) LIKE '%' || LOWER(:ttl) || '%'")
    List<Article> findAllByTitle(String ttl);

    @Query("SELECT a FROM Article a WHERE LOWER(a.heading) = LOWER(:ttl)")
    Optional<Article> findOneByTitle(String ttl);
}
