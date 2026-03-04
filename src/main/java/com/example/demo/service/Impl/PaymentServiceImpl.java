package com.example.demo.service.Impl;

import com.example.demo.dto.PaymentInfoDto;
import com.example.demo.entity.PaymentEntity;
import com.example.demo.repository.PaymentRepository;
import com.example.demo.service.PaymentInfoProjection;
import com.example.demo.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaymentServiceImpl implements PaymentService {
    @Autowired
    private PaymentRepository paymentRepository;

    @Override
    public PaymentEntity getPaymentInfo(Integer paymentId) {
        return paymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found with ID: " + paymentId));
    }

    @Override
    public PaymentInfoDto getPaymentDetails(Integer paymentId) {
        PaymentInfoProjection projection = paymentRepository.getPaymentInfoById(paymentId);

        if (projection == null) {
            throw new RuntimeException("Không tìm thấy giao dịch với ID: " + paymentId);
        }
        PaymentInfoDto dto = new PaymentInfoDto();
        dto.setPaymentId(projection.getPaymentId());
        dto.setCustomerName(projection.getCustomerName());
        dto.setPaymentDate(projection.getPaymentDate());
        dto.setStaffName(projection.getStaffName());
        dto.setRentalId(projection.getRentalId());
        dto.setFilmTitle(projection.getFilmTitle());
        dto.setStoreId(projection.getStoreId());
        dto.setAmount(projection.getAmount());

        // 3. Trả về DTO hoàn chỉnh
        return dto;
    }

}
