package com.stock.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.stock.modal.Wallet;

public interface WalletRepository extends JpaRepository<Wallet,Long> {
	Wallet findByUserId(Long userId);

}
