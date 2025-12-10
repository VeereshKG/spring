package com.xworkz.coreapp.dto;

import lombok.*;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
public class MovieDTO {
    private int movieId;
    private String title;
    private String director;
    private String language;
    private String genre;
    private int duration;
}
