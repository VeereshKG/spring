package com.xworkz.coreapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.stereotype.Component;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
public class BankAccountDTO {
    private int id;
    private String name;
    private String accountNo;
    private String bankName;
    private double balance;
    private String ifsc;
    private String branch;
    private String accountType;
}
