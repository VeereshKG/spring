package com.xworkz.coreapp.dto;

import lombok.*;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Component
public class EmployeeDTO {
    private int id;
    private String name;
    private String department;
    private String designation;
    private double salary;
    private long phoneNo;
    private String email;
    private String location;
}
