package com.xworkz.dependecnyapp.college;

import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@Component
public class College {

    @Value("1")
    private int id;

    @Value("SIT")
    private String name;

    @Autowired
    Student student;
}
