package com.xworkz.coreapp.dto;

import lombok.*;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Component
public class HotelDTO {
    private int hotelId;
    private String name;
    private String location;
    private int rooms;
    private double pricePerNight;
    private String rating;
    private boolean isAvailable;
    private String contactNo;
}
