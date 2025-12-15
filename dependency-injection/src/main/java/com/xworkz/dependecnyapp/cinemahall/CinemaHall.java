package com.xworkz.dependecnyapp.cinemahall;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class CinemaHall {

    public CinemaHall() {
        System.out.println("CinemaHall default cons invoked");
    }

    @Value("6")
    private int hallId;

    @Value("INOX")
    private String name;

    @Autowired
    private TicketCounter ticketCounter;
}
