package com.example.Library_system;

import com.example.Library_system.Books.Book;
import com.example.Library_system.Books.BookEntity;
import com.example.Library_system.Books.BookMapper;
import com.example.Library_system.Books.BookSearchFilter;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import org.jspecify.annotations.Nullable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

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

    public List<Book> searchAllByFilter(
            BookSearchFilter filter
    ) {
        int pageSize = filter.pageSize() != null ?
                filter.pageSize() : 10;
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

        return pageResult.getContent().stream()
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
}
