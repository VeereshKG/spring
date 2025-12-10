package com.xworkz.coreapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
public class AirportDTO {
    private int id;
    private String name;
    private String city;
    private int terminals;
    private boolean international;
    private double rating;
    private String contact;
    private String openingTime;
}
