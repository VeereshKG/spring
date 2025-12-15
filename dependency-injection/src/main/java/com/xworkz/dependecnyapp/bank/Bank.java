package com.xworkz.dependecnyapp.bank;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class Bank {

    public Bank() {
        System.out.println("Bank default cons invoked");
    }

    @Value("2")
    private int bankId;

    @Value("SBI")
    private String name;

    @Autowired
    private Account account;
}
