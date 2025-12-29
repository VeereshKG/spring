package com.xworkz.jobapp.service;

import com.xworkz.jobapp.dao.JobPortalDAO;
import com.xworkz.jobapp.dto.UserRegisterDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class JobPortalServiceImpl implements JobPortalService {

    @Autowired
    private JobPortalDAO dao;

    @Override
    public boolean validateAndSave(UserRegisterDTO dto) {
        if (dto == null) return false;

        if (dto.getFirstName() == null || dto.getFirstName().length() < 2) return false;
        if (dto.getEmail() == null || !dto.getEmail().contains("@")) return false;
        if (dto.getPhoneNo() < 1000000000L) return false;
        if (dto.getQualification() == null) return false;
        if (dto.getExperience() == null) return false;

        return dao.save(dto);
    }

    @Override
    public UserRegisterDTO findByEmail(String email) {
        if (email != null && !email.isEmpty()) {
            return dao.findByEmail(email);
        }
        return null;
    }

    @Override
    public boolean updateByEmail(UserRegisterDTO dto) {
        return dao.updateByEmail(dto);
    }

    @Override
    public boolean deleteByEmail(String email) {
        if (email != null && !email.isEmpty()) {
            return dao.deleteByEmail(email);
        }
        return false;
    }
}
