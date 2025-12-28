package com.xworkz.bloodapp.service;

import com.xworkz.bloodapp.dao.DonorAccountDAO;
import com.xworkz.bloodapp.dto.DonorAccountDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Component;

@Component
public class DonorAccountServiceImpl implements DonorAccountService {

    @Autowired
    private DonorAccountDAO dao;


    @Override
    public boolean validateAndSave(DonorAccountDTO dto) {
        if (dto == null) {
            return false;
        }

        boolean valid = true;

        if (dto.getDonorEmail() == null || !dto.getDonorEmail().contains("@")) {
            valid = false;
        }

        if (dto.getDonorDob() == null || dto.getDonorDob().isEmpty()) {
            valid = false;
        }
        if (dto.getDonorFirstName() == null || dto.getDonorFirstName().length() < 3) {
            valid = false;
        }

        if (dto.getDonorLastName() == null || dto.getDonorLastName().length() < 1) {
            valid = false;
        }

        if (dto.getDonorZipCode() <= 0 || String.valueOf(dto.getDonorZipCode()).length() != 6) {
            valid = false;
        }

        if (dto.getDonorUserName() == null || dto.getDonorUserName().length() < 4) {
            valid = false;
        }
        if (dto.getDonorPassword() == null || dto.getDonorPassword().length() < 6) {
            valid = false;
        }

        if (!dto.getDonorPassword().equals(dto.getDonorConfirmPassword())) {
            valid = false;
        }

        if (valid) {
            return dao.save(dto);
        }
        return false;
    }

    @Override
    public DonorAccountDTO findByUserName(String userName) {

        if (userName == null || userName.length() < 3) {
            return null;
        }

        return dao.findByUserName(userName);
    }

    @Override
    public boolean updateDonor(DonorAccountDTO dto) {
        if (dto.getDonorUserName() != null && !dto.getDonorUserName().isEmpty()){
            return dao.updateDonorDetails(dto);
        }
        return false;
    }

    @Override
    public boolean deleteByUserName(String userName) {
        if (userName == null || userName.isEmpty()) {
            System.out.println("Invalid username");
            return false;
        }

        return dao.deleteByUserName(userName);
    }
    }



