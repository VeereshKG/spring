package com.xworkz.foodapp.food;

import org.springframework.stereotype.Component;

@Component
public class Rice {

    private String type;
    private double price;

    public Rice() {
        System.out.println("CurdRice constructor invoked");
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String toString() {
        return "CurdRice{texture='" + type + "', price=" + price + "}";
    }
}
