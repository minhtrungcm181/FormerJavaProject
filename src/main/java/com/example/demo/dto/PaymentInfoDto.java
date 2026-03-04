package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class PaymentInfoDto {
    private String paymentId;
    private String customerName;
    private String paymentDate;
    private String staffName;
    private Integer rentalId;
    private String filmTitle;
    private String storeId;
    private Integer amount;
}
