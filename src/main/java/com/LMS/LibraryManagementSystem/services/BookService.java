package com.LMS.LibraryManagementSystem.services;

import com.LMS.LibraryManagementSystem.repositories.BookRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
public class BookService {
    private final BookRepository bookRepository;
    private final ModelMapper modelMapper;

    public BookService(BookRepository bookRepository, ModelMapper modelMapper) {
        this.bookRepository = bookRepository;
        this.modelMapper = modelMapper;
    }

    // Get a list of all books

    // Get a single book by id

    // Create a new book

    // Update a book details

    // Delete a book

    // Find books by title

    // Find books publishhed after a certain date

    // Find all books by a specific author
}
