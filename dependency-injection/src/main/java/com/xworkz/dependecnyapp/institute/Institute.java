package com.xworkz.dependecnyapp.institute;

import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@Component
public class Institute {

    @Value("1")
    private int id;
    @Value("X-Workz")
    private String instituteName;

    @Autowired
    Trainee trainee;
}
