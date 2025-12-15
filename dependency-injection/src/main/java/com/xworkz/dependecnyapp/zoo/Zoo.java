package com.xworkz.dependecnyapp.zoo;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class Zoo {

    public Zoo() {
        System.out.println("Zoo default cons invoked");
    }

    @Value("10")
    private int zooId;

    @Value("Mysore Zoo")
    private String name;

    @Autowired
    private Animal animal;
}
