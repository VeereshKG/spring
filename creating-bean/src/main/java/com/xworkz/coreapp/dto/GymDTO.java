package com.xworkz.coreapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
public class GymDTO {
    private int id;
    private String name;
    private String location;
    private int capacity;
    private boolean personalTrainerAvailable;
    private String timing;
    private String manager;
    private double membershipFee;
}
