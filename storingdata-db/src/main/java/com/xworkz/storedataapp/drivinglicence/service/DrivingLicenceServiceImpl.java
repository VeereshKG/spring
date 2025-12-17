package com.xworkz.storedataapp.drivinglicence.service;


import com.xworkz.storedataapp.drivinglicence.dao.DrivingLicenceDAO;
import com.xworkz.storedataapp.drivinglicence.dto.DrivingLicenceDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DrivingLicenceServiceImpl implements DrivingLicenceService {

    @Autowired
    DrivingLicenceDAO dao;

@Override
public void validate(DrivingLicenceDTO dto){

    boolean isInvalid = false;

    if (dto == null) {
        isInvalid = true;

    } else if (dto.getName() == null || dto.getName().trim().length() < 3) {
        isInvalid = true;

    } else if (dto.getAge() <= 18 || dto.getAge() > 100) {
        isInvalid = true;

    } else if (dto.getAddress() == null || dto.getAddress().trim().isEmpty()) {
        isInvalid = true;

    } else if (String.valueOf(dto.getAadhar()).length() != 12) {
        isInvalid = true;

    } else if (String.valueOf(dto.getMobile()).length() != 10) {
        isInvalid = true;
    }

    if (isInvalid) {
        System.out.println("Entered Data is Invalid");
    } else {

            dao.save(dto);
        }
    }
}