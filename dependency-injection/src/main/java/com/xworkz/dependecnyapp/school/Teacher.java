package com.xworkz.dependecnyapp.school;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class Teacher {

    public Teacher() {
        System.out.println("Teacher default cons invoked");
    }

    @Value("1")
    private int teacherId;

    @Value("Maths")
    private String subject;
}
