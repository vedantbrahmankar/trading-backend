package com.stock.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.stock.modal.ForgotPasswordToken;

public interface ForgotPasswordRepository extends JpaRepository<ForgotPasswordToken,String> {
	ForgotPasswordToken findByUserId(Long userId);
	

}
