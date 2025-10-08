package com.stock.service;

import com.stock.domain.VerificationType;
import com.stock.modal.ForgotPasswordToken;
import com.stock.modal.User;

public interface ForgotPasswordService {
            ForgotPasswordToken createToken(User user,String id,String otp,VerificationType verificationType,String sendTo);
            ForgotPasswordToken findById(String id);
            ForgotPasswordToken findByUser(Long userId);
            void deleteToken(ForgotPasswordToken token);
}
