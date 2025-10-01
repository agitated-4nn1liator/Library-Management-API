package com.LMS.LibraryManagementSystem.repositories;

import com.LMS.LibraryManagementSystem.entities.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
}
