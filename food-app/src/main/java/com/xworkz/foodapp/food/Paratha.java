package com.xworkz.foodapp.food;

import org.springframework.stereotype.Component;

@Component
public class Paratha {

    private int id;
    private double price;

    public Paratha() {
        System.out.println("Paratha constructor invoked");
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String toString() {
        return "Paratha{stuffing='" + id + "', price=" + price + "}";
    }
}
