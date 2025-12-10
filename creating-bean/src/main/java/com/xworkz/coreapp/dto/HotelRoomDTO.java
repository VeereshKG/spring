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
public class HotelRoomDTO {
    private int id;
    private String hotelName;
    private String roomType;
    private double pricePerNight;
    private int floor;
    private boolean availability;
    private int bedCount;
    private String view;
}
