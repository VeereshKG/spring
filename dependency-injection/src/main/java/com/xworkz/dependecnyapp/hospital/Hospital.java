package com.xworkz.dependecnyapp.hospital;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class Hospital {

    public Hospital() {
        System.out.println("Hospital default cons invoked");
    }

    @Value("101")
    private int hospitalId;

    @Value("Apollo Hospital")
    private String name;

    @Autowired
    private Doctor doctor;
}
