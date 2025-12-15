package com.xworkz.dependecnyapp.cinemahall;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class TicketCounter {

    public TicketCounter() {
        System.out.println("TicketCounter default cons invoked");
    }

    @Value("5")
    private int counterId;

    @Value("Online + Offline")
    private String mode;
}
