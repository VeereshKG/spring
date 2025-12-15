package com.xworkz.dependecnyapp.computer;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class Computer {

    public Computer() {
        System.out.println("Computer default cons invoked");
    }

    @Value("10")
    private int computerId;

    @Value("Desktop")
    private String type;

    @Autowired
    private CPU cpu;
}
