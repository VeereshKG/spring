package com.xworkz.dependecnyapp.bank;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class Account {

    public Account() {
        System.out.println("Account default cons invoked");
    }

    @Value("1")
    private int accountId;

    @Value("Savings")
    private String type;
}
