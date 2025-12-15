package com.xworkz.dependecnyapp.computer;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class CPU {

    public CPU() {
        System.out.println("CPU default cons invoked");
    }

    @Value("9")
    private int cpuId;

    @Value("Intel i7")
    private String model;
}
