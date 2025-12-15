package com.xworkz.dependecnyapp.laptop;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class Laptop {

    public Laptop() {
        System.out.println("Laptop default cons invoked");
    }

    @Value("101")
    private int id;

    @Value("Dell")
    private String brand;

    @Autowired
    private OperatingSystem operatingSystem;
}
