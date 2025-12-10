package com.xworkz.coreapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
public class LibraryDTO {
    private int id;
    private String name;
    private String city;
    private int books;
    private int members;
    private boolean digitalAccess;
    private String openingTime;
    private String closingTime;
}
