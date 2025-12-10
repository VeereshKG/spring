package com.xworkz.foodapp.food;

import org.springframework.stereotype.Component;

@Component
public class Vada {

    private String name;
    private double price;

    public Vada() {
        System.out.println("Vada constructor invoked");
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String toString() {
        return "Vada{style='" + name + "', price=" + price + "}";
    }
}
