package com.xworkz.dependecnyapp.hotel;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class Hotel {

    public  Hotel (){
        System.out.println("hotel default cons invoked");
    }

    @Value("1")
  private  int id ;
    @Value("Hotel Amoga")
    private String hotelName;

    @Autowired
     Floor floor;
}
