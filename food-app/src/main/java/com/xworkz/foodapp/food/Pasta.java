package com.xworkz.foodapp.food;

import org.springframework.stereotype.Component;

@Component
public class Pasta {

    private String name;
    private double price;

    public Pasta() {
        System.out.println("Pasta cons is invoked");
    }

    public void setName(String name) { this.name = name; }

    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return "Pasta{" + "name='" + name + '\'' + ", price=" + price + '}';
    }
}
