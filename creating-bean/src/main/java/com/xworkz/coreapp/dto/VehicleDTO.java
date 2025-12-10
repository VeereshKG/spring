package com.xworkz.coreapp.dto;

import lombok.*;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Component
public class VehicleDTO {
    private int vehicleId;
    private String model;
    private String brand;
    private String type;
    private String fuelType;
    private String color;
    private double price;
    private String registrationNo;
}
