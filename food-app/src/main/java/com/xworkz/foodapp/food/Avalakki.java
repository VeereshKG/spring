package com.xworkz.foodapp.food;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Avalakki {

    @Value("normal")
    private String variety;

    private double price;

    public Avalakki() {
        System.out.println("Avalakki constructor invoked");
    }

    public void setVariety(String variety) {
        this.variety = variety;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String toString() {
        return "Avalakki{variety='" + variety + "', price=" + price + "}";
    }
}
