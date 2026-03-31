package com.example.Library_system.Services;

import com.example.Library_system.Books.Book;
import com.example.Library_system.Books.BookEntity;
import com.example.Library_system.Books.BookMapper;
import com.example.Library_system.Books.BookSearchFilter;
import com.example.Library_system.LibraryRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LibraryService {
    private final LibraryRepository repository;

    private final BookMapper mapper;

    public LibraryService(LibraryRepository libraryRepository , BookMapper mapper) {
        this.repository = libraryRepository;
        this.mapper = mapper;
    }

    public Book addBook(
            Book book
    ) {
        if(book.id() != null) throw new IllegalStateException("Cannot set the id of a book");

        BookEntity entity = mapper.toEntity(book);
        entity.setUploadDate(LocalDateTime.now());

        return mapper.toDomain(repository.save(entity));
    }

    public List<Book> searchAllByFilter(
            BookSearchFilter filter
    ) {
        int pageSize = filter.pageSize() != null ?
                filter.pageSize() : 6;
        int pageNumber = filter.pageNum() != null ?
                filter.pageNum() : 0;

        var pageable = PageRequest.of(pageNumber, pageSize);

        Page<BookEntity> pageResult = repository.findAllByFilter(
                filter.id(),
                filter.author(),
                filter.uploadDate(),
                filter.uploaderId(),
                filter.language(),
                pageable
        );

        return pageResult.stream()
                .map(mapper::toDomain)
                .toList();
    }

    public Book updateBook(
            Long id,
            Book updatedBook
    ) {
        var oldBook = repository.findById(id).orElseThrow(() -> new EntityNotFoundException(
                "Book with id: " + id + " not found"
        ));

        var newBook = repository.save(new BookEntity(
                oldBook.getId(),
                updatedBook.title(),
                updatedBook.author(),
                updatedBook.pageCount(),
                updatedBook.uploadDate(),
                updatedBook.uploaderId(),
                updatedBook.language(),
                updatedBook.filePath()
        ));

        return mapper.toDomain(newBook);
    }

    public Void deleteBook(
            Long id
    ) {
        repository.deleteById(id);

        return null;
    }
}