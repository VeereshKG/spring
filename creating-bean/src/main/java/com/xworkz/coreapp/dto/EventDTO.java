package com.xworkz.coreapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
public class EventDTO {
    private int id;
    private String name;
    private String location;
    private String organizer;
    private String startDate;
    private String endDate;
    private int attendees;
    private String type;
}
