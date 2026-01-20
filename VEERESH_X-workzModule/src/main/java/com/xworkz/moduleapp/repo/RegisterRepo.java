package com.xworkz.moduleapp.repo;

import com.xworkz.moduleapp.entity.RegisterEntity;

public interface RegisterRepo {

    boolean save(RegisterEntity registerEntity);

    RegisterEntity EmailAndPhoneCheck(String email, String phone);

    String checkUser(String email);

    void updateCount(String email);

    int getCount(String email);

    void setCountToZero(String email);

    RegisterEntity findByEmail(String email);
}
