package com.example.Library_system.Controllers;

import com.example.Library_system.Books.Book;
import com.example.Library_system.Books.BookSearchFilter;
import com.example.Library_system.Language;
import com.example.Library_system.Services.LibraryService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController()
@RequestMapping("/api/books")
public class LibraryController {
    Logger log = LoggerFactory.getLogger(LibraryController.class);

    LibraryService libraryService;

    public LibraryController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @PostMapping("/add")
    public ResponseEntity<Book> addBook(
            @RequestBody @Valid Book book
    ) {
        log.info("Called method addBook. Book: " + book);

        return ResponseEntity.status(201).body(libraryService.addBook(book));
    }

    @GetMapping()
    public ResponseEntity<List<Book>> findBooksByFilter(
            @RequestParam(name = "id", required = false) Long id,
            @RequestParam(name = "author", required = false) String author,
            @RequestParam(name = "uploadDate", required = false) LocalDateTime uploadDate,
            @RequestParam(name = "uploaderId", required = false) Long uploaderId,
            @RequestParam(name = "language", required = false) Language language,
            @RequestParam(name = "pageNum", required = false) Integer pageNum,
            @RequestParam(name = "pageSize", required = false) Integer pageSize
    ){
        log.info("Called method findBooksByFilter");

        BookSearchFilter filter = new BookSearchFilter(
                id,
                author,
                uploadDate,
                uploaderId,
                language,
                pageNum,
                pageSize
        );

        return ResponseEntity.ok().body(libraryService.searchAllByFilter(filter));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Book> updateBook(
            @PathVariable("id") Long id,
            @RequestBody @Valid Book updatedBook
    ) {
        log.info("Called method updateBook with id: " + id);

        return ResponseEntity.ok().body(libraryService.updateBook(id, updatedBook));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteBook(
            @PathVariable("id") Long id
    ) {
        log.info("Called method deleteBook with id: " + id);

        return ResponseEntity.ok().body(libraryService.deleteBook(id));
    }

}