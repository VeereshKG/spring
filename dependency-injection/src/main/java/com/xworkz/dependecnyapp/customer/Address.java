package com.xworkz.dependecnyapp.customer;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class Address {

    public Address() {
        System.out.println("Address default cons invoked");
    }

    @Value("3")
    private int addressId;

    @Value("Bangalore")
    private String city;
}
