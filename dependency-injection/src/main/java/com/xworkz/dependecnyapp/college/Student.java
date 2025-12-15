package com.xworkz.dependecnyapp.college;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@Component

public class Student {

    @Value("1")
    private int id;

    @Value("shashank")
    private String name;
}
