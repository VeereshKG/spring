package com.xworkz.foodapp.food;

import org.springframework.stereotype.Component;

@Component
public class Upma {

    private String flavor;
    private double price;

    public Upma() {
        System.out.println("Upma constructor invoked");
    }

    public void setFlavor(String flavor) {
        this.flavor = flavor;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String toString() {
        return "Upma{flavor='" + flavor + "', price=" + price + "}";
    }
}
