package com.LMS.LibraryManagementSystem.dtos;

import lombok.Data;

import java.time.LocalDate;

@Data
public class BookDto {
    private String title;
    private LocalDate publishedDate;
    private String author;
}
