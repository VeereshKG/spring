package com.xworkz.moduleapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;
import javax.validation.constraints.Min;
import javax.validation.constraints.Max;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegisterDTO {

    @NotNull(message = "Name is required")
    @Size(min = 3, max = 30, message = "Name must be 3 to 30 characters")
    private String name;

    @NotNull(message = "Email is required")
    @Pattern(regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$", message = "Enter a valid email address")
    private String email;

    @NotNull(message = "Phone is required")
    @Pattern(regexp = "^[6-9][0-9]{9}$", message = "Phone must be 10 digits and start with 6-9")
    private String phone;

    @NotNull(message = "Age is required")
    @Min(value = 18, message = "Age must be at least 18")
    @Max(value = 60, message = "Age must be below 60")
    private Integer age;

    @NotNull(message = "Gender is required")
    private String gender;

    @NotNull(message = "Address is required")
    @Size(min = 5, max = 100, message = "Address must be 5 to 100 characters")
    private String address;

    @NotNull(message = "Password is required")
    @Size(min = 6, max = 20, message = "Password must be 6 to 20 characters")
    private String password;

    @NotNull(message = "Confirm Password is required")
    @Size(min = 6, max = 20, message = "Confirm Password must be 6 to 20 characters")
    private String confirmPassword;
}
