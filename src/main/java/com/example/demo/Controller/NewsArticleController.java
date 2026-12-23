package com.example.demo.Controller;

import com.example.demo.Api.ApiResponse;
import com.example.demo.Model.NewsArticle;
import com.example.demo.Service.NewsArticleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/newsarticle")
@RequiredArgsConstructor
public class NewsArticleController {
    private final NewsArticleService newsArticleService;

    @GetMapping("/display")
    public ResponseEntity<?> getAllNewsArticles(){
        return ResponseEntity.status(200).body(newsArticleService.getAllNewsArticles());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addNewsArticle(@RequestBody@Valid NewsArticle newsArticle, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        if (newsArticle.isPublished()){
            return ResponseEntity.status(400).body(new ApiResponse("News article 'is publish' status must be initially false."));
        }
        if (newsArticleService.addNewsArticle(newsArticle)){
            return ResponseEntity.status(200).body(new ApiResponse("New news article has been added successfully."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("News article cannot be added; the news article ID is already in use."));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateNewsArticle(@PathVariable String id, @RequestBody@Valid NewsArticle newsArticle, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        if (!id.matches("^1[0-9]*$")){
            return ResponseEntity.status(400).body(new ApiResponse("The entered ID is invalid."));
        }
        if (!newsArticle.getID().equals(id)){
            return ResponseEntity.status(400).body(new ApiResponse("Mismatch found; the updated news article content contains a mismatched ID compared to the requested one."));
        }
        if (newsArticleService.updateNewsArticle(id, newsArticle)){
            return ResponseEntity.status(200).body(new ApiResponse("News article content has been updated successfully."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("News article not found."));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteNewsArticle(@PathVariable String id){
        if (!id.matches("^1[0-9]*$")){
            return ResponseEntity.status(400).body(new ApiResponse("The entered ID is invalid."));
        }
        if (newsArticleService.deleteNewsArticle(id)){
            return ResponseEntity.status(200).body(new ApiResponse("News article content has been deleted successfully."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("News article not found."));
    }

    @PutMapping("/publish/{id}")
    public ResponseEntity<?> publishNewsArticle(@PathVariable String id){
        if (!id.matches("^1[0-9]*$")){
            return ResponseEntity.status(400).body(new ApiResponse("The entered ID is invalid."));
        }
        if (newsArticleService.publishNewsArticle(id)){
            return ResponseEntity.status(200).body(new ApiResponse("News article has been published successfully."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("News article not found, or it has been published already."));
    }

    @GetMapping("/get-published")
    public ResponseEntity<?> getAllPublishedNewsArticles(){
        if (newsArticleService.getAllPublishedNewsArticles().isEmpty()){
            return ResponseEntity.status(200).body(new ApiResponse("No news articles have been published yet."));
        }
        return ResponseEntity.status(200).body(newsArticleService.getAllPublishedNewsArticles());
    }

    @GetMapping("/get-by-category/{category}")
    public ResponseEntity<?> getNewsArticlesByCategory(@PathVariable String category){
        if (!category.matches("^((?i)politics(?-i))|((?i)sports(?-i)|((?i)technology(?-i)))$")){
            return ResponseEntity.status(400).body(new ApiResponse("There is no news article type that matches the requested type."));
        }
        if (newsArticleService.getNewsArticlesByCategory(category).isEmpty()){
            return ResponseEntity.status(200).body(new ApiResponse("No news articles in the '"+category.toLowerCase()+"' category yet."));
        }
        return ResponseEntity.status(200).body(newsArticleService.getNewsArticlesByCategory(category));
    }
}
