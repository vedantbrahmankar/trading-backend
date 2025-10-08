//package com.stock.service;

//
//import java.util.Optional;
//
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.stock.domain.VerificationType;
//import com.stock.modal.ForgotPasswordToken;
//import com.stock.modal.User;
//import com.stock.repository.ForgotPasswordRepository;
//
//@Service
//public class ForgotPasswordImpl implements ForgotPasswordService {
//	@Autowired
//	private ForgotPasswordRepository forgotPasswordRepository;
//
//	@Override
//	public ForgotPasswordToken createToken(User user, String id, String otp, VerificationType verificationType,
//			String sendTo) {
//		// TODO Auto-generated method stub
//		ForgotPasswordToken token=new ForgotPasswordToken();
//		token.setUser(user);
//		token.setSendTo(sendTo);
//		token.setVerificationType(verificationType);
//		token.setOtp(otp);
//		token.setId(id);
//		return forgotPasswordRepository.save(token);
//	}
//
//	@Override
//	public ForgotPasswordToken findById(String id) {
//		// TODO Auto-generated method stub
//		Optional<ForgotPasswordToken> token=forgotPasswordRepository.findById(id);
//		return token.orElse(null);
//	}
//
//	@Override
//	public ForgotPasswordToken findByUser(Long userId) {
//		// TODO Auto-generated method stub
//		return forgotPasswordRepository.findByUserId(userId);
//	}
//
//	@Override
//	public void deleteToken(ForgotPasswordToken token) {
//		forgotPasswordRepository.delete(token);
//		// TODO Auto-generated method stub
//		
//	}
//
//	@Override
//	public ForgotPasswordToken findById(String id) {
//		// TODO Auto-generated method stub
//		return null;
//	}
//	
//
//}
package com.stock.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.stock.domain.VerificationType;
import com.stock.modal.ForgotPasswordToken;
import com.stock.modal.User;
import com.stock.repository.ForgotPasswordRepository;

@Service
public class ForgotPasswordImpl implements ForgotPasswordService {
    
    @Autowired
    private ForgotPasswordRepository forgotPasswordRepository;

    @Override
    public ForgotPasswordToken createToken(User user, String id, String otp, VerificationType verificationType, String sendTo) {
        ForgotPasswordToken token = new ForgotPasswordToken();
        token.setUser(user);
        token.setSendTo(sendTo);
        token.setVerificationType(verificationType);
        token.setOtp(otp);
        token.setId(id);
        return forgotPasswordRepository.save(token);
    }

    @Override
    public ForgotPasswordToken findById(String id) {
        Optional<ForgotPasswordToken> token = forgotPasswordRepository.findById(id);
        return token.orElse(null);
    }

    @Override
    public ForgotPasswordToken findByUser(Long userId) {
        return forgotPasswordRepository.findByUserId(userId);
    }

    @Override
    public void deleteToken(ForgotPasswordToken token) {
        forgotPasswordRepository.delete(token);
    }
}
