package com.xworkz.jobapp.dao;

import com.xworkz.jobapp.dto.UserRegisterDTO;

public interface JobPortalDAO {
    boolean save(UserRegisterDTO dto);

    UserRegisterDTO findByEmail(String email);

    boolean updateByEmail(UserRegisterDTO dto);

    boolean deleteByEmail(String email);
}
