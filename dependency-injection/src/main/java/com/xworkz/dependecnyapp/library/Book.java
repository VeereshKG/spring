package com.xworkz.dependecnyapp.library;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class Book {

    public Book() {
        System.out.println("BookService default cons invoked");
    }

    @Value("1")
    private int serviceId;

    @Value("Library Management")
    private String serviceName;
}
