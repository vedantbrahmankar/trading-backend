//package com.stock.service;
//
//import org.springframework.beans.factory.annotation.Autowired;
//
//import org.springframework.stereotype.Service;
//
//import com.stock.modal.PaymentDetails;
//import com.stock.modal.User;
//import com.stock.repository.PaymentDetailsRepository;
//@Service
//public class PaymentDetailsServiceImpl implements PaymentDetailsService {
//    @Autowired
//    private PaymentDetailsRepository paymentDetailsRepository;
//	@Override
//	public PaymentDetails addPaymentDetails(String accountNumber, String accountHolderName, String ifsc,
//			String bankName, User user) {
//		// TODO Auto-generated method stub
//		PaymentDetails paymentDetails=new PaymentDetails();
//		paymentDetails.setAccountNumber(accountNumber);
//		paymentDetails.setAccountHolderName(accountHolderName);
//		paymentDetails.setIfsc(ifsc);
//		paymentDetails.setUser(user);
//		return paymentDetailsRepository.save(paymentDetails);
//		
//	}
//
//	@Override
//	public PaymentDetails getUserPaymentDetails(User user) {
//		// TODO Auto-generated method stub
//		return paymentDetailsRepository.findByUserId(user.getId());
//	}
//
//}
package com.stock.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.stock.modal.PaymentDetails;
import com.stock.modal.User;
import com.stock.repository.PaymentDetailsRepository;

@Service
public class PaymentDetailsServiceImpl implements PaymentDetailsService {

    @Autowired
    private PaymentDetailsRepository paymentDetailsRepository;

    @Override
    public PaymentDetails addPaymentDetails(String accountNumber, String accountHolderName, String ifsc,
                                            String bankName, User user) {
        PaymentDetails paymentDetails = new PaymentDetails();
        paymentDetails.setAccountNumber(accountNumber);
        paymentDetails.setAccountHolderName(accountHolderName);
        paymentDetails.setIfsc(ifsc);
        paymentDetails.setBankName(bankName); // ✅ Added missing line
        paymentDetails.setUser(user);
        return paymentDetailsRepository.save(paymentDetails);
    }

    @Override
    public PaymentDetails getUserPaymentDetails(User user) {
        return paymentDetailsRepository.findByUserId(user.getId());
    }
}
