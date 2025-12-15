package com.xworkz.dependecnyapp.hplaptop;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@Data
@AllArgsConstructor
public class HpLaptop {

    public HpLaptop() {
        System.out.println("Laptop default cons invoked");
    }

    @Value("4")
    private int laptopId;

    @Value("Dell")
    private String brand;

    @Autowired
    private Battery battery;
}
