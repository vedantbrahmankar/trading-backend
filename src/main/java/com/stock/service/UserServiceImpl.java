package com.stock.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.stock.config.JwtProvider;
import com.stock.domain.VerificationType;
import com.stock.modal.TwoFactorAuth;
import com.stock.modal.User;
import com.stock.repository.UserRepository;
@RestController
public class UserServiceImpl implements UserService{
	@Autowired
	private UserRepository userRepository;
	

	@Override
	public User findUserProfileByJwt(String jwt) throws Exception{
		String email=JwtProvider.getEmailFromToken(jwt);
		User user=userRepository.findByEmail(email);
		if(user==null) {
			throw new Exception("user not found");
		}
		// TODO Auto-generated method stub
		return user;
	}

	@Override
	public User findUserByEmail(String email) throws Exception {
		// TODO Auto-generated method stub
		User user=userRepository.findByEmail(email);
		if(user==null) {
			throw new Exception("user not found");
		}
		// TODO Auto-generated method stub
		return user;
	}
	

	@Override
	public User findUserById(Long userId) throws Exception {
		Optional<User> user=userRepository.findById(userId);
		// TODO Auto-generated method stub
		if(user.isEmpty()) {
			throw new Exception("user not found");
		}
		return user.get();
	}

	

	@Override
	public User updatePassword(User user, String newPassword) {
		// TODO Auto-generated method stub
		user.setPassword(newPassword);
		
		return userRepository.save(user);
	}

	@Override
	public User enableTwofactorAuthentication(VerificationType verificationType, String sendTo, User user) {
		// TODO Auto-generated method stub
		TwoFactorAuth twoFactorAuth=new TwoFactorAuth();
		twoFactorAuth.setEnabled(true);
		twoFactorAuth.setSendTo(verificationType);
		user.setTwoFactorAuth(twoFactorAuth);
		return userRepository.save(user);
	}

}
