package com.stock.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.stock.modal.PaymentDetails;

public interface PaymentDetailsRepository extends JpaRepository<PaymentDetails,Long> {
         PaymentDetails findByUserId(Long userId);
}
