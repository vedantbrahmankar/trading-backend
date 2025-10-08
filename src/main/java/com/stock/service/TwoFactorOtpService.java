package com.stock.service;
import com.stock.modal.TwoFactorOTP;
import com.stock.modal.User;
public interface TwoFactorOtpService {
	TwoFactorOTP createTwoFactorOtp(User user,String otp,String jwt); 
	TwoFactorOTP findByUser(Long userId);
	TwoFactorOTP findById(String id);
	boolean verifyTwofactorOtp(TwoFactorOTP twoFactorOtp,String otp);
	void deleteTwoFactorOtp(TwoFactorOTP twofactorOtp);
	

}
