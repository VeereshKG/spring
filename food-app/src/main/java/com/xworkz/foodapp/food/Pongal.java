package com.xworkz.foodapp.food;

import org.springframework.stereotype.Component;

@Component
public class Pongal {

    private String name;
    private double price;

    public Pongal() {
        System.out.println("Pongal constructor invoked");
    }

    public void setName(String  name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String toString() {
        return "Pongal{spicy=" + name + ", price=" + price + "}";
    }
}
