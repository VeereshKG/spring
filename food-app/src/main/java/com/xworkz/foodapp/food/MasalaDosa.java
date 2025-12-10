package com.xworkz.foodapp.food;

import org.springframework.stereotype.Component;

@Component
public class MasalaDosa {

    private boolean crispy;
    private double price;

    public MasalaDosa() {
        System.out.println("MasalaDosa constructor invoked");
    }

    public void setCrispy(boolean crispy) {
        this.crispy = crispy;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String toString() {
        return "MasalaDosa{crispy=" + crispy + ", price=" + price + "}";
    }
}
