package com.xworkz.dependecnyapp.company;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class Company {

    public Company() {
        System.out.println("Company default cons invoked");
    }

    @Value("6")
    private int companyId;

    @Value("Infosys")
    private String name;

    @Autowired
    private Hr hr;
}
