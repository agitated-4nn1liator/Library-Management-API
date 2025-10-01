package com.LMS.LibraryManagementSystem.entities;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String title;

    private LocalDate publishedDate;

    // owning side for Book-Author relationship
    @ManyToOne
    private Author author;
}
