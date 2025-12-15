package com.xworkz.dependecnyapp.airport;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@Component
public class Terminal {
    @Value("1")
    private int id;

    @Value("KIATernimal")
    private String terminalName;
}
