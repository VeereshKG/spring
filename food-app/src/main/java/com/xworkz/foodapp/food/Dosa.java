package com.xworkz.foodapp.food;

import org.springframework.stereotype.Component;

@Component
public class Dosa {

    private String variety;
    private double price;

    public Dosa() {
        System.out.println("Dosa constructor invoked");
    }

    public void setVariety(String variety) {
        this.variety = variety;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String toString() {
        return "Dosa{variety='" + variety + "', price=" + price + "}";
    }
}
