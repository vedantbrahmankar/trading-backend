package com.stock.service;

import com.stock.modal.PaymentDetails;

import com.stock.modal.User;

public interface PaymentDetailsService {
        public PaymentDetails addPaymentDetails(String accountNumber,
        		String accountHolderName,
        		String ifsc,String bankName,User user
        		);
        public PaymentDetails getUserPaymentDetails(User user);
}
