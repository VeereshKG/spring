package com.xworkz.dependecnyapp.browser;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class Browser {

    public Browser(){
        System.out.println("Browser default cons invoked");
    }

    @Value("1")
    private int id;
    @Value("Chrome")
    private String name;
    @Autowired
    private Internet internet;
}
