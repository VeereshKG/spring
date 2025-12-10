package com.xworkz.coreapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
public class GadgetDTO {
    private int id;
    private String name;
    private String brand;
    private String type;
    private double price;
    private int warrantyMonths;
    private String color;
    private boolean inStock;
}
