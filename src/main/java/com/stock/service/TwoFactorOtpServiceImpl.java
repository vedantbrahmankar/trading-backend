package com.stock.service;

import java.util.Optional;


import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.stock.modal.TwoFactorOTP;
import com.stock.modal.User;
import com.stock.repository.TwoFactorOtpRepository;
@Service
public class TwoFactorOtpServiceImpl implements TwoFactorOtpService {
	@Autowired
    private TwoFactorOtpRepository twoFactorOtpRepository;
	@Override
	public TwoFactorOTP createTwoFactorOtp(User user, String otp, String jwt) {
		// TODO Auto-generated method stub
		UUID uuid=UUID.randomUUID();
		String id=uuid.toString();
		TwoFactorOTP twoFactorOTP=new TwoFactorOTP();
		twoFactorOTP.setOtp(otp);
		twoFactorOTP.setJwt(jwt);
		twoFactorOTP.setId(id);
		twoFactorOTP.setUser(user);
		
		return twoFactorOtpRepository.save(twoFactorOTP);
	}

	@Override
	public TwoFactorOTP findByUser(Long userId) {
	    Optional<TwoFactorOTP> opt = twoFactorOtpRepository.findByUserId(userId);
	    return opt.orElse(null);
	}


	@Override
	public TwoFactorOTP findById(String id) {
		Optional<TwoFactorOTP> opt=twoFactorOtpRepository.findById(id);
		// TODO Auto-generated method stub
		return opt.orElse(null);
	}

	@Override
	public boolean verifyTwofactorOtp(TwoFactorOTP twoFactorOtp, String otp) {
		// TODO Auto-generated method stub
		return twoFactorOtp.getOtp().equals(otp);
	}

	@Override
	public void deleteTwoFactorOtp(TwoFactorOTP twoFactorOtp) {
		twoFactorOtpRepository.delete(twoFactorOtp);
		// TODO Auto-generated method stub
		
	}
     
}
