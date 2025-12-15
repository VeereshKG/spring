package com.xworkz.dependecnyapp.flight;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class Pilot {

    public Pilot() {
        System.out.println("Pilot default cons invoked");
    }

    @Value("7")
    private int pilotId;

    @Value("Captain")
    private String rank;
}
