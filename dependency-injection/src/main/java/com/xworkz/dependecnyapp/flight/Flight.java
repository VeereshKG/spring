package com.xworkz.dependecnyapp.flight;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class Flight {

    public Flight() {
        System.out.println("Flight default cons invoked");
    }

    @Value("8")
    private int flightId;

    @Value("Indigo")
    private String airline;

    @Autowired
    private Pilot pilot;
}
