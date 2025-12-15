package com.xworkz.dependecnyapp.tv;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class TV {

    public TV() {
        System.out.println("TV default cons invoked");
    }

    @Value("6")
    private int tvId;

    @Value("Samsung")
    private String brand;

    @Autowired
    private Remote remote;
}
