//package com.stock.service;

//
//import java.math.BigDecimal;
//
//import java.util.Optional;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.stock.domain.OrderType;
//import com.stock.modal.User;
//import com.stock.modal.Wallet;
//import com.stock.repository.WalletRepository;
//
//import jakarta.persistence.criteria.Order;
//
//
//@Service
//public class WalletServiceImpl implements WalletService {
//	@Autowired
//	private WalletRepository walletRepository;
//
//	@Override
//	public Wallet getUserWallet(User user) {
//		Wallet wallet=walletRepository.findByUserId(user.getId());
//		if(wallet==null) {
//			wallet=new Wallet();
//			wallet.setUser(user);
//		}
//		// TODO Auto-generated method stub
//		return wallet;
//	}
//
//	@Override
//	public Wallet addBalanceToWallet(Wallet wallet, Long money) {
//		BigDecimal balance=wallet.getBalance();	
//		BigDecimal newBalance=balance.add(BigDecimal.valueOf(money));
//		wallet.setBalance(newBalance);
//		return walletRepository.save(wallet);
//	}
//
//	@Override
//	public Wallet findWalletById(Long id) throws Exception {
//		// TODO Auto-generated method stub
//		Optional<Wallet> wallet=walletRepository.findById(id);
//		if(wallet.isPresent()) {
//		return wallet.get();
//		}
//		throw new Exception("Wallet not found");
//	}
//	
//
//	@Override
//	public Wallet walletToWalletTransfer(User sender, Wallet receiverWallet, Long amount) throws Exception {
//		// TODO Auto-generated method stub
//		Wallet senderWallet=getUserWallet(sender);
//		if(senderWallet.getBalance().compareTo(BigDecimal.valueOf(amount))<0) {
//			throw new Exception("Insufficient balance...");
//		}
//		BigDecimal senderBalance=senderWallet.getBalance().subtract(BigDecimal.valueOf(amount));
//		senderWallet.setBalance(senderBalance);
//		walletRepository.save(senderWallet);
//		BigDecimal receiverBalance=receiverWallet.getBalance().add(BigDecimal.valueOf(amount));
//		receiverWallet.setBalance(receiverBalance);
//		walletRepository.save(receiverWallet);
//		return senderWallet;
//	}
//
//	@Override
//	public Wallet payOrderPayment(Order order, User user) {
//		Wallet wallet=getUserWallet(user);
//		if(order.getOrderType().equals(OrderType.BUY)) {
//			BigDecimal newBalance=wallet.getBalance().subtract(order.getPrice());
//			if(newBalance.compareTo(order.getPrice())<0) {
//				throw new Exception("Insufficient funds for this transaction");
//				
//			}
//			wallet.setBalance(newBalance);
//		}
//		else {
//			BigDecimal newBalance=wallet.getBalance().add(order.getPrice());
//			wallet.setBalance(newBalance);
//		}
//		walletRepository.save(wallet);
//		
//		return wallet;
//	}
//
//}
package com.stock.service;

import java.math.BigDecimal;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.stock.domain.OrderType;
import com.stock.modal.Order;
import com.stock.modal.User;
import com.stock.modal.Wallet;
import com.stock.repository.WalletRepository;

@Service
public class WalletServiceImpl implements WalletService {

    @Autowired
    private WalletRepository walletRepository;

    @Override
    public Wallet getUserWallet(User user) {
        Wallet wallet = walletRepository.findByUserId(user.getId());
        if (wallet == null) {
            wallet = new Wallet();
            wallet.setUser(user);
            wallet.setBalance(BigDecimal.ZERO); // Initialize balance to avoid null errors
            walletRepository.save(wallet);
        }
        return wallet;
    }

    @Override
    public Wallet addBalanceToWallet(Wallet wallet, Long money) {
        BigDecimal balance = wallet.getBalance();
        BigDecimal newBalance = balance.add(BigDecimal.valueOf(money));
        wallet.setBalance(newBalance);
        return walletRepository.save(wallet);
    }

    @Override
    public Wallet findWalletById(Long id) throws Exception {
        return walletRepository.findById(id)
                .orElseThrow(() -> new Exception("Wallet not found"));
    }

    @Override
    public Wallet walletToWalletTransfer(User sender, Wallet receiverWallet, Long amount) throws Exception {
        Wallet senderWallet = getUserWallet(sender);

        if (senderWallet.getBalance().compareTo(BigDecimal.valueOf(amount)) < 0) {
            throw new Exception("Insufficient balance...");
        }

        BigDecimal senderBalance = senderWallet.getBalance().subtract(BigDecimal.valueOf(amount));
        senderWallet.setBalance(senderBalance);
        walletRepository.save(senderWallet);

        BigDecimal receiverBalance = receiverWallet.getBalance().add(BigDecimal.valueOf(amount));
        receiverWallet.setBalance(receiverBalance);
        walletRepository.save(receiverWallet);

        return senderWallet;
    }

    @Override
    public Wallet payOrderPayment(Order order, User user) throws Exception {
        Wallet wallet = getUserWallet(user);

        if (order.getOrderType().equals(OrderType.BUY)) {
            BigDecimal newBalance = wallet.getBalance().subtract(order.getPrice());

            if (newBalance.compareTo(BigDecimal.ZERO) < 0) {
                throw new Exception("Insufficient funds for this transaction");
            }

            wallet.setBalance(newBalance);
        } else { // Assuming it's a SELL order
            BigDecimal newBalance = wallet.getBalance().add(order.getPrice());
            wallet.setBalance(newBalance);
        }

        return walletRepository.save(wallet);
    }

	@Override
	public Wallet addBalance(Wallet userWallet, long l) {
		// TODO Auto-generated method stub
		return null;
	}
}

