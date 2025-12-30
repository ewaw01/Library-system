package com.example.Library_system;

import com.example.Library_system.Books.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibraryRepository extends JpaRepository<BookEntity, Long> {

}
