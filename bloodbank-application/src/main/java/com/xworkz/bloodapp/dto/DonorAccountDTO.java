package com.xworkz.bloodapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DonorAccountDTO {

    private String donorEmail;
    private String donorDob;
    private String donorId;
    private String donorFirstName;
    private String donorLastName;
    private int donorZipCode;
    private String donorUserName;
    private String donorPassword;
    private String donorConfirmPassword;


    public DonorAccountDTO(String email, String dob, String donorId, String firstName, String lastName, int zipCode, String userName1) {
        this.donorEmail = email;
        this.donorDob = dob;
        this.donorId = donorId;
        this.donorFirstName = firstName;
        this.donorLastName = lastName;
        this.donorZipCode = zipCode;
        this.donorUserName = userName1;
    }
}
