package com.xworkz.foodapp.food;

import org.springframework.stereotype.Component;

@Component
public class Food {

    private String name;
    private double price;

    public Food() {
        System.out.println("Food cons is invoked");
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Food{" +
                "name='" + name + '\'' +
                ", price=" + price +
                '}';
    }
}
