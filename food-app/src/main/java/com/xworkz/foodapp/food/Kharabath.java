package com.xworkz.foodapp.food;

import org.springframework.stereotype.Component;

@Component
public class Kharabath {

    private boolean spicy;
    private double price;

    public Kharabath() {
        System.out.println("Kharabath constructor invoked");
    }

    public void setSpicy(boolean spicy) {
        this.spicy = spicy;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String toString() {
        return "Kharabath{spicy=" + spicy + ", price=" + price + "}";
    }
}
