package com.xworkz.dependecnyapp.company;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class Hr {

    public Hr() {
        System.out.println("hr default cons invoked");
    }

    @Value("5")
    private int hrId;

    @Value("Recruitment")
    private String function;
}
