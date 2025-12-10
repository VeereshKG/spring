package com.xworkz.foodapp.food;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Burger {

    private String name;

    private double price;

    public Burger() {
        System.out.println("Burger cons is invoked");
    }

    @Value("chess")
    public void setName(String name) { this.name = name; }


    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return "Burger{" + "name='" + name + '\'' + ", price=" + price + '}';
    }
}
