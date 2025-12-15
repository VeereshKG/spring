package com.xworkz.dependecnyapp.itcompany;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class ItCompany {

    public ItCompany() {
        System.out.println("Company default cons invoked");
    }

    @Value("10")
    private int companyId;

    @Value("X-Workz")
    private String name;

    @Autowired
    private Employee employee;
}
