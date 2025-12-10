package com.xworkz.foodapp.food;

import org.springframework.stereotype.Component;

@Component
public class Idli {

    private String type;
    private double price;

    public Idli() {
        System.out.println("Idli constructor invoked");
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String toString() {
        return "Idli{type='" + type + "', price=" + price + "}";
    }
}
