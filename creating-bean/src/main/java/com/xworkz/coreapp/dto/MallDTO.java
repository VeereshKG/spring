package com.xworkz.coreapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
public class MallDTO {
    private int id;
    private String name;
    private String city;
    private double area;
    private int shops;
    private boolean parkingAvailable;
    private String openingTime;
    private String closingTime;
}
