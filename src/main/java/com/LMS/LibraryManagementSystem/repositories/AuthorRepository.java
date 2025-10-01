package com.LMS.LibraryManagementSystem.repositories;

import com.LMS.LibraryManagementSystem.entities.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author, Long> {
}
