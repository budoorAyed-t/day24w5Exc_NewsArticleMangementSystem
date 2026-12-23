package com.example.demo.Model;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class NewsArticle {
    private final String emptyMessage = " field cannot be empty.";
    @NotEmpty(message = "ID"+emptyMessage)
    @Size(min = 5, max =5, message = "ID must consist of 5 digits.")
    @Pattern(regexp = "^1[0-9]*$", message = "ID can only accept digits, and must begin with number '1'.")
    private String ID;
    @NotEmpty(message = "Title"+emptyMessage)
    @Size(min = 1, max= 100, message = "Title length must be between 1 to 100 characters.")
    private String title;
    @NotEmpty(message = "Author"+emptyMessage)
    @Size(min = 5, max = 20, message = "Author length must be between 5 to 20 characters.")
    private String author;
    @NotEmpty(message = "Content"+emptyMessage)
    @Size(min = 200, message = "Content must contain at least 200 characters.")
    private String content;
    @NotEmpty(message = "Category"+emptyMessage)
    @Pattern(regexp = "^((?i)politics(?-i))|((?i)sports(?-i)|((?i)technology(?-i)))$",
            message = "There are only three available categories: politics, sports, and technology.")
    private String category;
    @NotEmpty(message = "Image URL"+emptyMessage)
    private String imageUrl;
    private boolean isPublished;
    @Future(message = "Publish date must be a future date.")
    private LocalDate publishDate;

}
