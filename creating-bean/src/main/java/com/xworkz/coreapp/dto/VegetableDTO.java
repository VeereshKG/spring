package com.xworkz.coreapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
public class VegetableDTO {
    private int id;
    private String name;
    private String color;
    private double pricePerKg;
    private boolean seasonal;
    private int stockQuantity;
    private String origin;
    private boolean organic;
}
