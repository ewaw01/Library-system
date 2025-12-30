package com.example.Library_system.Books;

import org.springframework.stereotype.Component;

@Component
public class BookMapper {
    public BookEntity toEntity(Book book) {
        return new BookEntity(
                book.id(),
                book.title(),
                book.author(),
                book.pageCount(),
                book.uploadDate(),
                book.uploaderId(),
                book.language(),
                book.filePath()
        );
    }
    public Book toDomain(BookEntity entity) {
        return new Book(
                entity.getId(),
                entity.getTitle(),
                entity.getAuthor(),
                entity.getPageCount(),
                entity.getUploadDate(),
                entity.getUploaderId(),
                entity.getLanguage(),
                entity.getFilePath()
        );
    }
}
