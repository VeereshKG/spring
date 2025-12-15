package com.xworkz.dependecnyapp.temple;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class Priest {

    public Priest() {
        System.out.println("Priest default cons invoked");
    }

    @Value("5")
    private int priestId;

    @Value("Pujari")
    private String role;
}
