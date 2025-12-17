package com.xworkz.storedataapp.drivinglicence.dto;

import lombok.*;

import java.io.Serializable;


@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString
public class DrivingLicenceDTO {

    private int id;
    private String name;
    private int age;
    private String address;
    private long aadhar;
    private long mobile;

}
