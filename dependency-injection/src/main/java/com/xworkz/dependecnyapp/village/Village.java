package com.xworkz.dependecnyapp.village;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class Village {

    public Village() {
        System.out.println("Village default cons invoked");
    }

    @Value("4")
    private int villageId;

    @Value("Kolar")
    private String name;

    @Autowired
    private Panchayat panchayat;
}
