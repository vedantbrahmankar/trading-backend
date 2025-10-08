package com.stock.service;
import com.stock.domain.VerificationType;
import com.stock.modal.User;

public interface UserService {
	public User findUserProfileByJwt(String jwt) throws Exception ;
	public User findUserByEmail(String email) throws Exception;
	public User findUserById(Long userId) throws Exception;
	public User enableTwofactorAuthentication(VerificationType verification,String sendTo,User user);
	User updatePassword(User user, String newPassword);

}
