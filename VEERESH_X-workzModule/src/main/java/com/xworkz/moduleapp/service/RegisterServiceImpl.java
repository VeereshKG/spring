package com.xworkz.moduleapp.service;

import com.xworkz.moduleapp.dto.RegisterDTO;
import com.xworkz.moduleapp.entity.RegisterEntity;
import com.xworkz.moduleapp.exception.UserNotFounException;
import com.xworkz.moduleapp.repo.RegisterRepo;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

@Service
public class RegisterServiceImpl implements RegisterService {

    @Autowired
    private RegisterRepo registerRepo;

    private static final String SECRET = "passwordSecret16";


    private SecretKey getKey() {
        return new SecretKeySpec(SECRET.getBytes(StandardCharsets.UTF_8), "AES");
    }

    private String encrypt(String plainText) {
        try {
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.ENCRYPT_MODE, getKey());
            byte[] encrypted = cipher.doFinal(plainText.getBytes());
            return Base64.getEncoder().encodeToString(encrypted);
        } catch (Exception e) {
            throw new RuntimeException("Error encrypting password", e);
        }
    }

    private String decrypt(String cipherText) {
        try {
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.DECRYPT_MODE, getKey());
            byte[] decoded = Base64.getDecoder().decode(cipherText);
            byte[] original = cipher.doFinal(decoded);
            return new String(original);
        } catch (Exception e) {
            throw new RuntimeException("Error decrypting password", e);
        }
    }

    @Override
    public boolean save(RegisterDTO dto) {

        if (dto == null || dto.getEmail() == null || dto.getPhone() == null) {
            return false;
        }

        RegisterEntity existing = registerRepo.EmailAndPhoneCheck(dto.getEmail(), dto.getPhone());

        if (existing != null) {
            return false;
        }

        if (!dto.getPassword().equals(dto.getConfirmPassword())) {
            return false;
        }

        dto.setPassword(encrypt(dto.getPassword()));
        dto.setConfirmPassword(null);

        RegisterEntity entity = new RegisterEntity();
        BeanUtils.copyProperties(dto, entity);

        return registerRepo.save(entity);
    }


    @Override
    public RegisterDTO validateLoginAndGetUser(String email, String password) {
        if (email == null || password == null) return null;

        RegisterEntity entity = registerRepo.findByEmail(email);
        if (entity == null) return null;

        String decrypted = decrypt(entity.getPassword());
        if (!decrypted.equals(password)) return null;

        RegisterDTO dto = new RegisterDTO();
        BeanUtils.copyProperties(entity, dto);

        return dto;
    }

    @Override
    public RegisterDTO checkUser(String email, String password) throws UserNotFounException {

        if (email == null || email.isEmpty()) {
            throw new UserNotFounException("Invalid email");
        }
        if (password == null || password.isEmpty()) {
            throw new UserNotFounException("Invalid password");
        }

        String encryptedPwd = registerRepo.checkUser(email);

        if (encryptedPwd != null && !encryptedPwd.isEmpty()) {
            String decryptedPassword = decrypt(encryptedPwd);

            if (decryptedPassword.equals(password)) {
                RegisterEntity entity = registerRepo.findByEmail(email);

                RegisterDTO dto = new RegisterDTO();
                BeanUtils.copyProperties(entity, dto);
                return dto;
            } else {
                int count = registerRepo.getCount(email);
                throw new UserNotFounException(
                        "Invalid password, you have " + (3 - (count + 1)) + " attempts!!"
                );
            }
        } else {
            throw new UserNotFounException("User Not Found!!");
        }
    }


    @Override
    public void updateCount(String email) {
        registerRepo.updateCount(email);
    }

    @Override
    public int getCount(String email) {
        return registerRepo.getCount(email);
    }

    @Override
    public void setCountToZero(String email) {
        registerRepo.setCountToZero(email);
    }

}