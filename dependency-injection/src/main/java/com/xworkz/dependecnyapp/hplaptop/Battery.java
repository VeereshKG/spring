package com.xworkz.dependecnyapp.hplaptop;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@Data
@AllArgsConstructor
public class Battery {

    public Battery() {
        System.out.println("Battery default cons invoked");
    }

    @Value("3")
    private int batteryId;

    @Value("Lithium")
    private String type;
}
