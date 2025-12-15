package com.xworkz.dependecnyapp.laptop;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class OperatingSystem {

    public OperatingSystem() {
        System.out.println("OperatingSystem default cons invoked");
    }

    @Value("1")
    private int osId;

    @Value("Windows 11")
    private String osName;
}
