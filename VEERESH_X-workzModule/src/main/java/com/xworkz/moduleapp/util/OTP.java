package com.xworkz.moduleapp.util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

import java.security.SecureRandom;

@Component
public class OTP {

    @Autowired
    private JavaMailSender mailSender;

    public String generateOtp() {
        return String.valueOf(100000 + new SecureRandom().nextInt(900000));
    }

    public void sendMail(String toEmail, String otp) {

        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setFrom("kgveeresh683@gmail.com");
        msg.setTo("kgveeresh683@gmail.com");
        msg.setSubject("OTP Verification");
        msg.setText(
                "Your OTP for password reset is: " + otp +
                        "This OTP is valid for 1 minute."
        );

        mailSender.send(msg);
    }
}
