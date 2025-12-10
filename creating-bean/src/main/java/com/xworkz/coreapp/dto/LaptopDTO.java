package com.xworkz.coreapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
public class LaptopDTO {
    private int id;
    private String brand;
    private String model;
    private String processor;
    private int ramGB;
    private int storageGB;
    private double price;
    private String color;
}
