package com.example.Library_system;

import com.example.Library_system.Books.BookEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;

public interface LibraryRepository extends JpaRepository<BookEntity, Long> {
    @Query("""
        SELECT b FROM BookEntity b
        WHERE (:id IS NULL OR b.id = :id) AND
        (CAST(:author AS string) IS NULL OR b.author = :author) AND
        (CAST(:uploadDate AS timestamp) IS NULL OR b.uploadDate = :uploadDate) AND
        (:uploaderId IS NULL OR b.uploaderId = :uploaderId) AND
        (CAST(:language AS string) IS NULL OR b.language = :language)
    """)
    Page<BookEntity> findAllByFilter(
            @Param("id") Long id,
            @Param("author") String author,
            @Param("uploadDate") LocalDateTime uploadDate,
            @Param("uploaderId") Long uploaderId,
            @Param("language") Language language,
            Pageable pageable
    );

}