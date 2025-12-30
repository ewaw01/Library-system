package com.example.Library_system.Books;

import com.example.Library_system.Language;

import java.time.LocalDateTime;

public record BookSearchFilter(
        Long id,
        String author,
        LocalDateTime uploadDate,
        Long uploaderId,
        Language language,
        Integer pageNum,
        Integer pageSize
) {
}
