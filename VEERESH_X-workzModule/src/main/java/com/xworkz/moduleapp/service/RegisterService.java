package com.xworkz.moduleapp.service;

import com.xworkz.moduleapp.dto.RegisterDTO;
import com.xworkz.moduleapp.entity.RegisterEntity;
import com.xworkz.moduleapp.exception.UserNotFounException;

public interface RegisterService {

    boolean save(RegisterDTO dto);

    RegisterDTO validateLoginAndGetUser(String email, String password);

    RegisterDTO  checkUser(String email, String password) throws UserNotFounException;

    void updateCount(String email);

    int getCount(String email);

    void setCountToZero(String email);
}
