package com.xworkz.dependecnyapp.zoo;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class Animal {

    public Animal() {
        System.out.println("Animal default cons invoked");
    }

    @Value("9")
    private int animalId;

    @Value("Lion")
    private String name;
}
