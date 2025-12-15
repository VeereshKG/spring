package com.xworkz.dependecnyapp.browser;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class Internet {

    public Internet(){
        System.out.println("Internet default cons invoked");
    }

    @Value("1")
    private int internetId;
    @Value("jio")
    private String internetName;

}
