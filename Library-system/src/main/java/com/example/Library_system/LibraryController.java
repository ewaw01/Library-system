package com.example.Library_system;

import com.example.Library_system.Books.Book;
import com.example.Library_system.Books.BookEntity;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController()
@RequestMapping("/books")
public class LibraryController {
    Logger log = LoggerFactory.getLogger(LibraryController.class);

    LibraryService libraryService;

    public LibraryController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @PostMapping()
    public ResponseEntity<Book> addBook(
            @RequestBody @Valid Book book
    ) {
        log.info("Adding new book: " + book);

        return ResponseEntity.status(201).body(libraryService.addBook(book));
    }

}
