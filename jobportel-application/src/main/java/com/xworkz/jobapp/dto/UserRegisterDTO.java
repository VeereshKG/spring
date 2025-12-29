package com.xworkz.jobapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRegisterDTO {

    private int id;
    private String firstName;
    private String lastName;
    private String email;
    private long phoneNo;
    private String dob;
    private String gender;
    private String qualification;
    private String specialization;
    private String collegeName;
    private int yearOfPassing;
    private String cgpa;
    private String experience;
    private String skills;
    private String currentCompany;
    private String currentRole;
    private String currentSalary;
    private String technicalSummary;

    public UserRegisterDTO(String firstname, String lastName, String email1, long phone, String qualification, String experience, String skills, String company, String role, String salary) {
        this.firstName = firstname;
        this.lastName = lastName;
        this.email = email1;
        this.phoneNo = phone;
        this.qualification = qualification;
        this.experience = experience;
        this.skills = skills;
        this.currentCompany = company;
        this.currentRole = role;
        this.currentSalary = salary;
    }
}
