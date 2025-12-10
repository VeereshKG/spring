package com.xworkz.coreapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
public class MuseumDTO {
    private int id;
    private String name;
    private String city;
    private String type;
    private int entryFee;
    private boolean guidedTours;
    private String openingTime;
    private String closingTime;
}
