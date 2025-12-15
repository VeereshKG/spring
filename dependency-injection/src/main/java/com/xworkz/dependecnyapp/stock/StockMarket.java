package com.xworkz.dependecnyapp.stock;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class StockMarket {

    public StockMarket() {
        System.out.println("StockMarket default cons invoked");
    }

    @Value("6")
    private int marketId;

    @Value("NSE")
    private String name;

    @Autowired
    private Broker broker;
}
