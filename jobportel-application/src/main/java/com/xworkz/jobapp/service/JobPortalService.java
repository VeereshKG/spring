package com.xworkz.jobapp.service;

import com.xworkz.jobapp.dto.UserRegisterDTO;

public interface JobPortalService {


    boolean validateAndSave(UserRegisterDTO dto);

    UserRegisterDTO findByEmail(String email);

    boolean updateByEmail(UserRegisterDTO dto);

    boolean deleteByEmail(String email);
}
