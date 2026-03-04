package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;


import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "payment")
@Data
public class PaymentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "customer_id")
    private String customerId;
    @Column(name = "staff_id")
    private String staffId;
    @Column(name = "amount")
    private BigDecimal amount;
    @Column(name = "payment_date")
    private LocalDateTime paymentDate;
}
