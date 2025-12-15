package com.xworkz.dependecnyapp.hospital;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class Doctor {

    public Doctor() {
        System.out.println("Doctor default cons invoked");
    }

    @Value("1")
    private int doctorId;

    @Value("Cardiologist")
    private String specialization;
}
