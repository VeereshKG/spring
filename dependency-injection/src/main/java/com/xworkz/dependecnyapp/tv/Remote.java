package com.xworkz.dependecnyapp.tv;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class Remote {

    public Remote() {
        System.out.println("Remote default cons invoked");
    }

    @Value("5")
    private int remoteId;

    @Value("IR Remote")
    private String type;
}
