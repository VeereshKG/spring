package com.xworkz.coreapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
public class HospitalDTO {
    private int id;
    private String name;
    private String city;
    private int beds;
    private boolean emergencyAvailable;
    private String specialty;
    private String contactNumber;
    private double rating;
}
