package com.LMS.LibraryManagementSystem.services;

import com.LMS.LibraryManagementSystem.repositories.AuthorRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
public class AuthorService {
    private final AuthorRepository authorRepository;
    private final ModelMapper modelMapper;

    public AuthorService(AuthorRepository authorRepository, ModelMapper modelMapper) {
        this.authorRepository = authorRepository;
        this.modelMapper = modelMapper;
    }

    // Get a list of all authors

    // Get a sinngle author by id

    // Cretae a new author

    // Update an author details

    // Delete an author

    // Find authors by name
}
