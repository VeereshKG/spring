package com.xworkz.coreapp.dto;

import lombok.*;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Component
public class StudentDTO {
    private int rollNo;
    private String name;
    private String course;
    private int year;
    private int age;
    private long phoneNo;
    private String email;
    private String address;
}
