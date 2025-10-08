package com.stock.service;

import java.util.List;


import com.stock.modal.User;
import com.stock.modal.Withdrawal;

public interface WithdrawalService {
	Withdrawal requestWithdrawal(Long amount,User user);
	Withdrawal procedWithwithdrawal(Long withdrawalId,boolean accept) throws Exception;
	List<Withdrawal> getUsersWithdrawalHistory(User user);
	List<Withdrawal> getAllWithdrawalRequest();
	
}
