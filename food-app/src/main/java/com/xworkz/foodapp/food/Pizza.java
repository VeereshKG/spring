package com.xworkz.foodapp.food;

import org.springframework.stereotype.Component;

@Component
public class Pizza {

    private String name;
    private double price;

    public Pizza() {
        System.out.println("Pizza cons is invoked");
    }

    public void setName(String name) { this.name = name; }

    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return "Pizza{" + "name='" + name + '\'' + ", price=" + price + '}';
    }
}
