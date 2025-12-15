package com.xworkz.dependecnyapp.library;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class Library {

    public Library() {
        System.out.println("Library default cons invoked");
    }

    @Value("1")
    private int libraryId;

    @Value("Central Library")
    private String name;

    @Autowired
    private Book book;
}
