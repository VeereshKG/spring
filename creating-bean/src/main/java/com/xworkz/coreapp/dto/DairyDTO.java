package com.xworkz.coreapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
public class DairyDTO {
    private int id;
    private String name;
    private String type;
    private double pricePerLitre;
    private int stockQuantity;
    private String brand;
    private boolean organic;
    private String expiryDate;
}
