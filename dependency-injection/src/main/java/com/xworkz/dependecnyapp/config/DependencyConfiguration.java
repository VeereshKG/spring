package com.xworkz.dependecnyapp.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.xworkz.dependecnyapp")
public class DependencyConfiguration {

    public DependencyConfiguration(){
        System.out.println("DependencyConfiguration cons is invoked");
    }
}
