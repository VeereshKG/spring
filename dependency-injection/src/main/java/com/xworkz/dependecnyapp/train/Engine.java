package com.xworkz.dependecnyapp.train;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class Engine {

    public Engine() {
        System.out.println("Train Engine default cons invoked");
    }

    @Value("7")
    private int engineId;

    @Value("Diesel")
    private String type;
}
