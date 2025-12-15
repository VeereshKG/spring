package com.xworkz.dependecnyapp.court;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class Court {

    public Court() {
        System.out.println("Court default cons invoked");
    }

    @Value("4")
    private int courtId;

    @Value("Civil Court")
    private String type;

    @Autowired
    private Judge judge;
}
