package com.xworkz.coreapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
public class SpiceDTO {
    private int id;
    private String name;
    private String type;
    private double pricePer100g;
    private boolean hot;
    private String origin;
    private boolean organic;
    private String brand;
}
