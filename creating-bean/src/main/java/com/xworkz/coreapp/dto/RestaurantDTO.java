package com.xworkz.coreapp.dto;

import lombok.*;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
public class RestaurantDTO {
    private int id;
    private String name;
    private String location;
    private String cuisineType;
    private double rating;
    private long contactNo;
    private String openingTime;
    private String closingTime;
}
