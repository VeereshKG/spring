package com.xworkz.dependecnyapp.banklocker;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@Component
public class Assests {

    @Value("1")
   private int id;
}
