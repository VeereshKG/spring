package com.xworkz.moduleapp.service;

import com.xworkz.moduleapp.dto.RegisterDTO;
import com.xworkz.moduleapp.exception.UserNotFounException;

public interface RegisterService {

    boolean save(RegisterDTO dto);

    RegisterDTO findByEmail(String email, String password) throws UserNotFounException;

    void updateCount(String email);

    int getCount(String email);

    void setCountToZero(String email);

    void sendOtp(String email);

    boolean checkOtp(String email, String otp);

    void resetPwd(String email, String pwd);
}
