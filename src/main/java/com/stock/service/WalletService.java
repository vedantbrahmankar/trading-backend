package com.stock.service;

import com.stock.modal.Order;  
import com.stock.modal.User;
import com.stock.modal.Wallet;

public interface WalletService {
    Wallet getUserWallet(User user);
    Wallet addBalanceToWallet(Wallet wallet, Long money);
    Wallet findWalletById(Long id) throws Exception;
    Wallet walletToWalletTransfer(User sender, Wallet receiverWallet, Long amount) throws Exception;
    Wallet payOrderPayment(Order order, User user) throws Exception; // Now correctly defined
	Wallet addBalance(Wallet userWallet, long l);
}
