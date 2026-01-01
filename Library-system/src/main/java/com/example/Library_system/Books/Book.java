package com.example.Library_system.Books;

import com.example.Library_system.Language;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

public record Book(
    Long id,
    String title,
    String author,
    @Min(value = 1, message = "Page count must be at least 1")
    Long pageCount,
    @NotNull
    @PastOrPresent
    LocalDateTime uploadDate,
    @NotNull
    Long uploaderId,
    Language language,
    String filePath
) {
    public Book {
        uploadDate = LocalDateTime.now();
    }
}
