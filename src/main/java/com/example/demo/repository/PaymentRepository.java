package com.example.demo.repository;

import com.example.demo.dto.PaymentInfoDto;
import com.example.demo.entity.PaymentEntity;
import com.example.demo.service.PaymentInfoProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentRepository extends JpaRepository<PaymentEntity, Integer> {
    @Query(value = """
        SELECT 
            CAST(p.payment_id AS VARCHAR) AS paymentId,
            c.first_name || ' ' || c.last_name AS customerName,
            CAST(p.payment_date AS VARCHAR) AS paymentDate,
            s.first_name || ' ' || s.last_name AS staffName,
            p.rental_id AS rentalId,
            f.title AS filmTitle,
            CAST(i.store_id AS VARCHAR) AS storeId,
            p.amount AS amount
        FROM payment p
        INNER JOIN staff s ON p.staff_id = s.staff_id
        INNER JOIN customer c ON p.customer_id = c.customer_id
        LEFT JOIN rental r ON p.rental_id = r.rental_id
        LEFT JOIN inventory i ON r.inventory_id = i.inventory_id
        LEFT JOIN film f ON i.film_id = f.film_id
        WHERE p.payment_id = :paymentId
    """, nativeQuery = true)
    PaymentInfoProjection getPaymentInfoById(@Param("paymentId") Integer paymentId);
}
