package com.xworkz.dependecnyapp.airport;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Component
@Scope("prototype")
public class Airport {

    @Value("1")
    private int id;
    @Value("KIA")
    private String airportName;

    @Autowired
    Terminal terminal;
}
