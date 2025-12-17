package com.xworkz.storedataapp.insurance.service;

import com.xworkz.storedataapp.insurance.dao.InsuranceDAO;
import com.xworkz.storedataapp.insurance.dto.VehicleInsuranceDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
public class InsuranceServiceImpl implements InsuranceService {

    @Autowired
    private InsuranceDAO dao;

    @Override
    public void validate(VehicleInsuranceDTO vehicleInsuranceDTO) {

        boolean isInvalid = false;

        if (vehicleInsuranceDTO == null) {
            isInvalid = true;
        } else if (vehicleInsuranceDTO.getOwnerName() == null || vehicleInsuranceDTO.getOwnerName().length() < 3) {
            isInvalid = true;
        } else if (vehicleInsuranceDTO.getVehicleNumber() == null) {
            isInvalid = true;
        } else if (vehicleInsuranceDTO.getVehicleType() == null) {
            isInvalid = true;
        } else if (vehicleInsuranceDTO.getInsuranceType() == null) {
            isInvalid = true;
        } else if (vehicleInsuranceDTO.getAmount() == 0.0) {
            isInvalid = true;
        }
        if (isInvalid) {
            System.out.println("data is ");

        }else {
            dao.save(vehicleInsuranceDTO);
        }

        System.out.println("saving done");
    }
}

