package com.xworkz.coreapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
public class PaintingDTO {
    private int id;
    private String title;
    private String artist;
    private String style;
    private double price;
    private String medium;
    private String year;
    private String location;
}
