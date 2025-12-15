package com.xworkz.dependecnyapp.watch;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class Strap {

    public Strap() {
        System.out.println("Strap default cons invoked");
    }

    @Value("9")
    private int strapId;

    @Value("Silicone")
    private String material;
}
