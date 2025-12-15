package com.xworkz.dependecnyapp.temple;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class Temple {

    public Temple() {
        System.out.println("Temple default cons invoked");
    }

    @Value("6")
    private int templeId;

    @Value("ISKCON")
    private String name;

    @Autowired
    private Priest priest;
}
