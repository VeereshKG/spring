package com.xworkz.dependecnyapp.school;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class School {

    public School() {
        System.out.println("School default cons invoked");
    }

    @Value("1")
    private int schoolId;

    @Value("Government High School")
    private String name;

    @Autowired
    private Teacher teacher;
}
