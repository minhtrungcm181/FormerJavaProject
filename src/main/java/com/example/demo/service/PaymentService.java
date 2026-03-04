package com.example.demo.service;

import com.example.demo.dto.PaymentInfoDto;
import com.example.demo.entity.PaymentEntity;


public interface PaymentService {
    PaymentEntity getPaymentInfo(Integer paymentId);
    PaymentInfoDto getPaymentDetails(Integer paymentId);
}
