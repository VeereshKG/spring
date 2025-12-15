package com.xworkz.dependecnyapp.court;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class Judge {

    public Judge() {
        System.out.println("Judge default cons invoked");
    }

    @Value("3")
    private int judgeId;

    @Value("District Judge")
    private String designation;
}
