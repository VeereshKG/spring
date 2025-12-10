package com.xworkz.foodapp.food;

import org.springframework.stereotype.Component;

@Component
public class FriedRice {

    private String name;
    private double price;

    public FriedRice() {
        System.out.println("FriedRice cons is invoked");
    }

    public void setName(String name) { this.name = name; }

    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return "FriedRice{" + "name='" + name + '\'' + ", price=" + price + '}';
    }
}
