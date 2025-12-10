package com.xworkz.coreapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.stereotype.Component;

@ToString
@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
public class ClinicDTO {
    private int id;
    private String name;
    private String location;
    private int capacity;
    private boolean emergency;
    private String doctorInCharge;
    private String openingTime;
    private String closingTime;
}
