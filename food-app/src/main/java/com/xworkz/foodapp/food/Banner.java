package com.xworkz.foodapp.food;

import lombok.Data;
import lombok.Setter;
import lombok.ToString;
import org.springframework.stereotype.Component;

@Data
@Component
public class Banner {

    private int id;
    private String bannerName;
}
