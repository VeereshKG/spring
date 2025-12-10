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
public class FlightDTO {
    private int id;
    private String flightNo;
    private String airline;
    private String source;
    private String destination;
    private double price;
    private String departureTime;
    private String arrivalTime;
}
