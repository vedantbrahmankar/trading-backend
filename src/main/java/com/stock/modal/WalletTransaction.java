package com.stock.modal;

import java.time.LocalDate;

import com.stock.domain.WalletTansactionType;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

public class WalletTransaction {
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private Long id;
	@ManyToOne
	private Wallet wallet;
	private WalletTansactionType type;
	private LocalDate date;
	private String transferId;
	private String purpose;
	private Long amount;
	public Long getAmount() {
		// TODO Auto-generated method stub
		return null;
	}
	

}
