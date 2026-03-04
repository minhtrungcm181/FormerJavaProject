package com.example.demo.controller;

import com.example.demo.dto.PaymentInfoDto;
import com.example.demo.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {
    @Autowired
    private PaymentService paymentService;

    @GetMapping("/{id}")
    public ResponseEntity<PaymentInfoDto> getPaymentInfo(@PathVariable("id") Integer id) {
        try {
            PaymentInfoDto paymentInfo = paymentService.getPaymentDetails(id);
            return ResponseEntity.ok(paymentInfo);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}