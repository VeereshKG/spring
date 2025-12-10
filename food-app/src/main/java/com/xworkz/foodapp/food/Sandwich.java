package com.xworkz.foodapp.food;

import org.springframework.stereotype.Component;

@Component
public class Sandwich {

    private String name;
    private double price;

    public Sandwich() {
        System.out.println("Sandwich cons is invoked");
    }

    public void setName(String name) { this.name = name; }

    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return "Sandwich{" + "name='" + name + '\'' + ", price=" + price + '}';
    }
}
