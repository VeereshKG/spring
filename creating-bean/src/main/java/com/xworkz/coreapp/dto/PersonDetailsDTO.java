package com.xworkz.coreapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.stereotype.Component;

@ToString
@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
public class PersonDetailsDTO {

    private int id;
    private String firstName;
    private String lastName;
    private int age;
    private long phoneNo;
    private char gender;
    private String dob;
    private String location;


}
