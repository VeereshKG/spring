package com.xworkz.coreapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
public class TrainDTO {
    private int id;
    private String name;
    private String source;
    private String destination;
    private String departureTime;
    private String arrivalTime;
    private int durationMinutes;
    private double ticketPrice;
}
