package com.xworkz.dependecnyapp.tractor;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class Tractor {

    public Tractor() {
        System.out.println("Tractor default cons invoked");
    }

    @Value("3")
    private int tractorId;

    @Value("Mahindra")
    private String brand;
}
