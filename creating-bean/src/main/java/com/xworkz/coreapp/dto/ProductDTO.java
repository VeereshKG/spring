package com.xworkz.coreapp.dto;

import lombok.*;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Component
public class ProductDTO {
    private int productId;
    private String productName;
    private String brand;
    private double price;
    private int quantity;
    private String category;
    private String mfgDate;
    private String expDate;
}
