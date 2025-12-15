package com.xworkz.dependecnyapp.hotel;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class Floor {

    public Floor(){
        System.out.println("Floor default cons invoked");
    }

    @Value("1")
    private int floorId;
    @Value("5")
    private int floorNumber;
}
