package com.xworkz.dependecnyapp.mobile;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class Mobile {

    public Mobile() {
        System.out.println("Mobile default cons invoked");
    }

    @Value("201")
    private int id;

    @Value("Samsung")
    private String model;

    @Autowired
    private Sim sim;
}
