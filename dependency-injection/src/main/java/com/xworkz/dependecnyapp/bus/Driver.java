package com.xworkz.dependecnyapp.bus;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class Driver {

    public Driver() {
        System.out.println("Driver default cons invoked");
    }

    @Value("9")
    private int driverId;

    @Value("Ravi")
    private String name;
}
