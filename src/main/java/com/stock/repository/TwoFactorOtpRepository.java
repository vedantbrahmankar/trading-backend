package com.stock.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.stock.modal.TwoFactorOTP;

public interface TwoFactorOtpRepository extends JpaRepository<TwoFactorOTP, String> {
    Optional<TwoFactorOTP> findByUserId(Long userId);
}
