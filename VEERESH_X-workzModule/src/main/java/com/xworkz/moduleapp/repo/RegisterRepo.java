package com.xworkz.moduleapp.repo;

import com.xworkz.moduleapp.entity.RegisterEntity;

public interface RegisterRepo {

    boolean save(RegisterEntity registerEntity);

    RegisterEntity EmailAndPhoneCheck(String email, String phone);

    RegisterEntity findByEmail(String email);

    void updateCount(String email);

    int getCount(String email);

    void setCountToZero(String email);

    void saveOtp(String email, String otp);

    RegisterEntity verifyOtp(String email, String otp);

    void resetPassword(String email, String password);
}
