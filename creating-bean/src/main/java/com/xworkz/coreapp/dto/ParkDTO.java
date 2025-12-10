package com.xworkz.coreapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
public class ParkDTO {
    private int id;
    private String name;
    private String city;
    private double area;
    private boolean playground;
    private boolean parkingAvailable;
    private int entryFee;
    private String openingTime;
}
