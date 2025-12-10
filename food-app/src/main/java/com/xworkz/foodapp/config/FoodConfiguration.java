package com.xworkz.foodapp.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.xworkz.foodapp")
public class FoodConfiguration {

    public FoodConfiguration(){
        System.out.println("FoodConfiguration cons is invoked");
    }
}
