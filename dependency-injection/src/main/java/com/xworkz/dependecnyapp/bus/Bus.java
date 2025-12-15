package com.xworkz.dependecnyapp.bus;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class Bus {

    public Bus() {
        System.out.println("Bus default cons invoked");
    }

    @Value("10")
    private int busId;

    @Value("KSRTC")
    private String service;

    @Autowired
    private Driver driver;
}
