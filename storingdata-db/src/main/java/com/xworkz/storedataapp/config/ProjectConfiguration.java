package com.xworkz.storedataapp.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.xworkz.storedataapp")
public class ProjectConfiguration {

    public ProjectConfiguration(){
        System.out.println("invoking ProjectConfiguration");
    }
}
