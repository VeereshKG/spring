package com.xworkz.foodapp.food;

import org.springframework.stereotype.Component;

@Component
public class Puri {

    private int count;
    private double price;

    public Puri() {
        System.out.println("Puri constructor invoked");
    }

    public void setCount(int count) {
        this.count = count;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String toString() {
        return "Puri{count=" + count + ", price=" + price + "}";
    }
}
