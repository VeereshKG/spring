package com.xworkz.coreapp.dto;

import lombok.*;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Component
public class BookDTO {
    private int bookId;
    private String title;
    private String author;
    private String publisher;
    private int pages;
    private double price;
    private String genre;
    private String language;
}
