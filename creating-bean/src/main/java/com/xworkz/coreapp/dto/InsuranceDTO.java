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
public class InsuranceDTO {
    private int id;
    private String policyHolder;
    private String policyType;
    private double premium;
    private double coverageAmount;
    private String startDate;
    private String endDate;
    private boolean active;
}
