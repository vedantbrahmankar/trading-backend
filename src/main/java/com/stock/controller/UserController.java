package com.stock.controller;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.stock.ForgotPasswordTokenRequest;
import com.stock.domain.VerificationType;
import com.stock.modal.ForgotPasswordToken;
import com.stock.modal.User;
import com.stock.modal.VerificationCode;
import com.stock.request.ResetPasswordRequest;
import com.stock.response.ApiResponse;
import com.stock.response.AuthResponse;
import com.stock.service.EmailService;
import com.stock.service.ForgotPasswordService;
import com.stock.service.UserService;
import com.stock.service.VerificationCodeService;
import com.stock.utils.OtpUtils;

@RestController
public class UserController {
	@Autowired
	private UserService userService;
	@Autowired
	private VerificationCodeService verificationCodeService;
    @Autowired
    private EmailService emailService;
    @Autowired
    private ForgotPasswordService forgotPasswordService;
    @GetMapping("api/users/profile")
    public ResponseEntity<User> getUserProfile(@RequestHeader("Authorization") String jwt) throws Exception{
    	User user=userService.findUserProfileByJwt(jwt);
    	return new ResponseEntity<User>(user, HttpStatus.OK);
    }
    @PostMapping("api/users/verfication/{verificationType}/send-otp")
    public ResponseEntity<String> sendVerificationOtp(
    		@RequestHeader("Authorization") String jwt,
    		@PathVariable VerificationType verificationType) throws Exception{
 
    	User user=userService.findUserProfileByJwt(jwt);
    	VerificationCode verificationCode=verificationCodeService.getVerificationCodeByUser(user.getId());
    	if(verificationCode==null) {
    		verificationCode=verificationCodeService.sendVerificationCode(user, verificationType);
    		
    	}
    	if(verificationType.equals(VerificationType.EMAIL)) {
    		emailService.sendVerificationOtpEmail(user.getEmail(), verificationCode.getOtp());
    	}
    	return new ResponseEntity<>("Verification otp sent successfully", HttpStatus.OK);
    }
    @PatchMapping("api/users/enable-two-factor/verify-otp/{otp}")
    public ResponseEntity<User> enableTwoFactorAuthentication(
    		@PathVariable String otp,
    		@RequestHeader("Authorization") String jwt) throws Exception{
    	User user=userService.findUserProfileByJwt(jwt);
    	VerificationCode verificationCode=verificationCodeService.getVerificationCodeByUser(user.getId());
    	String sendTo=verificationCode.getVerificationType().equals(VerificationType.EMAIL)?
    			verificationCode.getEmail():verificationCode.getMobile();
    	boolean isVerified=verificationCode.getOtp().equals(otp);
    	if(isVerified) {
    		User updatedUser=userService.enableTwofactorAuthentication(verificationCode.getVerificationType(),sendTo,user);
    		verificationCodeService.deleteVerificationCodeById(verificationCode);
    		return new ResponseEntity<>(updatedUser,HttpStatus.OK);
    	}
    	throw new Exception("wrong otp");
    
    }
    @PostMapping("auth/users/reset-password/send-otp")
    public ResponseEntity<AuthResponse> sendForgotPasswordOtp(
 
    		@RequestBody ForgotPasswordTokenRequest req) throws Exception{
 
    	User user=userService.findUserByEmail(req.getSendTo());
    	String otp=OtpUtils.generateOTP();
    	UUID uuid=UUID.randomUUID();
    	String id=uuid.toString();
    	ForgotPasswordToken token=forgotPasswordService.findByUser(user.getId());
    	if(token==null) {
    		token=forgotPasswordService.createToken(user, id, otp,req.getVerificationType(),req.getSendTo());
    	}
    	if(req.getVerificationType().equals(VerificationType.EMAIL)) {
    		emailService.sendVerificationOtpEmail(user.getEmail(),token.getOtp());
    	}
    	AuthResponse response=new AuthResponse();
    	response.setSession(token.getId());
    	response.setMessage("Password reset otp sent successfully");
    	
    	return new ResponseEntity<>(response, HttpStatus.OK);
    }
    @PatchMapping("auth/users/reset-password/verify-otp")
    public ResponseEntity<ApiResponse> resetPassword(
    		@RequestParam String id,
    		@RequestBody ResetPasswordRequest req,
    		
    		@RequestHeader("Authorization") String jwt) throws Exception{
 
    	ForgotPasswordToken forgotPasswordToken= forgotPasswordService.findById(id);
    	boolean isVerified=forgotPasswordToken.getOtp().equals(req.getOtp());
    	if(isVerified) {
    		userService.updatePassword(forgotPasswordToken.getUser(),req.getPassword());
    		ApiResponse res=new ApiResponse();
    		res.setMessage("password updated successfully");
    		return new ResponseEntity<>(res,HttpStatus.ACCEPTED);
    	}
    	throw new Exception("wrong otp");
    }
}
