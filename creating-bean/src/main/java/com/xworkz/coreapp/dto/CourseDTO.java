package com.xworkz.coreapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.stereotype.Component;

@ToString
@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
public class CourseDTO {
    private int id;
    private String name;
    private String instructor;
    private String department;
    private int durationMonths;
    private double fee;
    private String schedule;
    private String mode;
}
