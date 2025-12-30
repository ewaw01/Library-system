package com.example.Library_system.Books;

import com.example.Library_system.Language;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Table(name = "Books")
@Entity
public class BookEntity {
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "title")
    String title;
    @Column(name = "author")
    String author;
    @Column(name = "page_count")
    Long pageCount;
    @Column(name = "upload_date")
    LocalDateTime uploadDate;
    @Column(name = "uploader_id")
    Long uploaderId;
    @Enumerated(EnumType.STRING)
    @Column(name = "language")
    Language language;
    @Column(name = "file_path")
    String filePath;

    public BookEntity(Long id, String title, String author, Long pageCount, LocalDateTime uploadDate, Long uploaderId, Language language, String filePath) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.pageCount = pageCount;
        this.uploadDate = uploadDate;
        this.uploaderId = uploaderId;
        this.language = language;
        this.filePath = filePath;
    }

    public BookEntity() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Long getPageCount() {
        return pageCount;
    }

    public void setPageCount(Long pageCount) {
        this.pageCount = pageCount;
    }

    public LocalDateTime getUploadDate() {
        return uploadDate;
    }

    public void setUploadDate(LocalDateTime uploadDate) {
        this.uploadDate = uploadDate;
    }

    public Long getUploaderId() {
        return uploaderId;
    }

    public void setUploaderId(Long uploaderId) {
        this.uploaderId = uploaderId;
    }

    public Language getLanguage() {
        return language;
    }

    public void setLanguage(Language language) {
        this.language = language;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }
}
