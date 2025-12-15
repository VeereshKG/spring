package com.xworkz.dependecnyapp.stock;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class Broker {

    public Broker() {
        System.out.println("Broker default cons invoked");
    }

    @Value("5")
    private int brokerId;

    @Value("Equity Trader")
    private String role;
}
