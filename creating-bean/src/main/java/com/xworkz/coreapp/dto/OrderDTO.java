package com.xworkz.coreapp.dto;

import lombok.*;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Component
public class OrderDTO {

    private int orderId;
    private String customerName;
    private String itemName;
    private int quantity;
    private double price;
    private String orderDate;
    private String paymentMode;
    private String status;
}
