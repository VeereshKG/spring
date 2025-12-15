package com.xworkz.dependecnyapp.customer;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class Customer {

    public Customer() {
        System.out.println("Customer default cons invoked");
    }

    @Value("4")
    private int customerId;

    @Value("Anil")
    private String name;

    @Autowired
    private Address address;
}
