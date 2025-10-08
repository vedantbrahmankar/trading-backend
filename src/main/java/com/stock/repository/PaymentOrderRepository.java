package com.stock.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.stock.modal.PaymentOrder;

public interface PaymentOrderRepository extends JpaRepository<PaymentOrder,Long> {

}
