package com.xworkz.coreapp.dto;

import lombok.*;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Component
public class CustomerDTO {
    private int id;
    private String name;
    private int age;
    private long phoneNo;
    private String email;
    private String address;
    private String city;
    private String gender;
}
