package com.xworkz.dependecnyapp.train;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class Train {

    public Train() {
        System.out.println("Train default cons invoked");
    }

    @Value("8")
    private int trainId;

    @Value("Express")
    private String name;

    @Autowired
    private Engine engine;
}
