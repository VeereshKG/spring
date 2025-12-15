package com.xworkz.dependecnyapp.institute;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@Component
public class Trainee {

    @Value("1")
    private int id;
    @Value("veeresh")
    private String traineeName;

}
