package com.xworkz.storedataapp.insurance.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VehicleInsuranceDTO {

    private String ownerName;
    private String vehicleNumber;
    private String vehicleType;
    private String InsuranceType;
    private double amount;
}
