package kz.kbtu.mobdev.backend.controller;

import kz.kbtu.mobdev.backend.dto.ArticleDetailsDto;
import kz.kbtu.mobdev.backend.dto.SaveArticleDto;
import kz.kbtu.mobdev.backend.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

@RestController
@RequestMapping("/api/articles")
public class ArticleController {
    @Autowired
    private ArticleService articleService;

    @GetMapping
    public ResponseEntity<?> getAllArticles(@RequestParam(required = false) String title) {
        if(Objects.isNull(title)){
            return ResponseEntity.ok(articleService.getAllArticles());
        }else{
            return ResponseEntity.ok(articleService.getArticlesByTitleKey(title));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getArticleById(@PathVariable int id) {
        ArticleDetailsDto dto = articleService.getArticleById(id);

        if(Objects.isNull(dto)){
            return new ResponseEntity<>("Article not found", HttpStatus.NOT_FOUND);
        }else{
            return ResponseEntity.ok(dto);
        }
    }

    @PostMapping
    public ResponseEntity<?> addArticle(@RequestBody SaveArticleDto dto) {
        return new ResponseEntity<>(articleService.addArticle(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateArticle(@PathVariable int id, @RequestBody SaveArticleDto dto) {
        ArticleDetailsDto updatedArticle = articleService.updateArticle(id, dto);

        if(Objects.isNull(updatedArticle)){
            return new ResponseEntity<>("Article not found", HttpStatus.NOT_FOUND);
        }else{
            return ResponseEntity.ok(updatedArticle);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteArticle(@PathVariable int id) {
        boolean deleted = articleService.deleteArticle(id);

        if(deleted){
//            return new ResponseEntity<>("Article has been successfully deleted", HttpStatus.NO_CONTENT);
            return new ResponseEntity<>("Article has been successfully deleted", HttpStatus.OK);
        }else{
            return new ResponseEntity<>("Article not found", HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/check-title-uniqueness/{ttl}")
    public ResponseEntity<?> checkTitleUniqueness(@PathVariable String ttl) {
        boolean isUnique = articleService.isArticleTitleUnique(ttl);

        if(isUnique){
            return ResponseEntity.ok("Title is unique");
        }else{
            return new ResponseEntity<>("Title is not unique", HttpStatus.BAD_REQUEST);
        }
    }
}
