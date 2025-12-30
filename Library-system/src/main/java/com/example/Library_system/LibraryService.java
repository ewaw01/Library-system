package com.example.Library_system;

import com.example.Library_system.Books.Book;
import com.example.Library_system.Books.BookMapper;
import org.springframework.stereotype.Service;

@Service
public class LibraryService {
    private LibraryRepository repository;

    private BookMapper mapper;

    public LibraryService(LibraryRepository libraryRepository , BookMapper mapper) {
        this.repository = libraryRepository;
        this.mapper = mapper;
    }

    public Book addBook(
            Book book
    ) {
        if(book.id() != null) throw new IllegalStateException("Cannot set the id of a book");

        var entity = mapper.toEntity(book);

        var savedEntity = repository.save(entity);

        return mapper.toDomain(savedEntity);
    }
}
