package com.xworkz.dependecnyapp.watch;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class SmartWatch {

    public SmartWatch() {
        System.out.println("SmartWatch default cons invoked");
    }

    @Value("10")
    private int watchId;

    @Value("Noise")
    private String brand;

    @Autowired
    private Strap strap;
}
