package com.example.Library_system.Controllers;

import com.example.Library_system.Books.Book;
import com.example.Library_system.Books.BookSearchFilter;
import com.example.Library_system.Language;
import com.example.Library_system.LibraryRepository;
import com.example.Library_system.Services.LibraryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Controller
public class LibraryViewController {
    Logger log = LoggerFactory.getLogger(LibraryViewController.class);
    LibraryRepository repository;

    LibraryService libraryService;

    public LibraryViewController(LibraryService libraryService, LibraryRepository repository) {
        this.libraryService = libraryService;
        this.repository = repository;
    }

    @GetMapping("/")
    public String home(Model model) {
        log.info("Home page");

        return "home";
    }

    @GetMapping("/web/books")
    public String findBooks(
            Model model,
            @RequestParam(defaultValue = "30", name = "pageSize", required = false) Integer pageSize,
            @RequestParam(defaultValue = "0", name = "pageNum", required = false) Integer pageNum,
            @RequestParam(name = "id", required = false) Long id,
            @RequestParam(name = "author", required = false) String author,
            @RequestParam(name = "uploadDate", required = false) LocalDateTime uploadDate,
            @RequestParam(name = "uploaderId", required = false) Long uploaderId,
            @RequestParam(name = "language", required = false) Language language
    ) {
        log.info("Find books page");

        BookSearchFilter filter = new BookSearchFilter(
                id,
                author,
                uploadDate,
                uploaderId,
                language,
                pageNum,
                pageSize
        );

        List<Book> books = libraryService.searchAllByFilter(filter);
        int totalBooks = books.size();
        int totalPages = (int) Math.ceil((double) totalBooks / pageSize);

        model.addAttribute("books", books != null ? books : new ArrayList<>());
        model.addAttribute("totalBooks", totalBooks);
        model.addAttribute("currentPage", pageNum != null ? pageNum : 0);
        model.addAttribute("pageSize", pageSize);
        model.addAttribute("totalPages", totalPages);

        model.addAttribute("authorFilter", author);
        model.addAttribute("languageFilter", language);
        model.addAttribute("uploaderIdFilter", uploaderId);
        model.addAttribute("allLanguages", Language.values());

        return "books/list";
    }

    @GetMapping("/about")
    public String aboutPage(Model model) {
        model.addAttribute("title", "О нашей библиотеке");
        model.addAttribute("pageTitle", "О нас");
        model.addAttribute("currentYear", LocalDate.now().getYear());

        model.addAttribute("libraryName", "Цифровая библиотека");
        model.addAttribute("foundedYear", 2026);
        model.addAttribute("description",
                "Современная платформа для управления коллекцией книг. " +
                        "Мы помогаем организовать вашу библиотеку и сделать доступ к книгам удобным.");

        model.addAttribute("contactEmail", "info@library-system.com");
        model.addAttribute("contactPhone", "+7 (999) 123-45-67");
        model.addAttribute("address", "г. Тумбанск, ул. Мышечная, д. 15");

        model.addAttribute("totalBooks", repository.count());
        model.addAttribute("totalAuthors", 40);
        model.addAttribute("activeUsers", 127);

        model.addAttribute("technologies", new String[] {
                "Spring Boot", "Java 17", "Thymeleaf", "Bootstrap 5",
                "PostgreSQL", "Spring Data JPA", "Spring MVC"
        });

        return "about";
    }

}