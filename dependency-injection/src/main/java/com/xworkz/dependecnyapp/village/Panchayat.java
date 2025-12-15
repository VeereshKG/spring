package com.xworkz.dependecnyapp.village;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class Panchayat {

    public Panchayat() {
        System.out.println("Panchayat default cons invoked");
    }

    @Value("3")
    private int panchayatId;

    @Value("Local Body")
    private String type;
}
