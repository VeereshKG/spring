package com.xworkz.dependecnyapp.tractor;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class Farm {

    public Farm() {
        System.out.println("Farm default cons invoked");
    }

    @Value("4")
    private int farmId;

    @Value("Organic Farm")
    private String type;

    @Autowired
    private Tractor tractor;
}
