package com.stock.service;

import com.razorpay.RazorpayException;
import com.stock.domain.PaymentMethod;
import com.stock.modal.PaymentOrder;
import com.stock.modal.User;
import com.stock.response.PaymentResponse;
import com.stripe.exception.StripeException;

public interface PaymentService {
     PaymentOrder createOrder(User user,Long amount,PaymentMethod paymentMethod);
     PaymentOrder getPaymentOrderById(Long id) throws Exception;
     Boolean ProccedPaymentOrder(PaymentOrder paymentOrder,String paymentId) throws RazorpayException;
     PaymentResponse createRazorpaypaymentLing(User user,Long amount) throws RazorpayException;
     PaymentResponse createStripepaymentLing(User user,Long amount,Long orderId) throws StripeException;
	PaymentOrder savePaymentOrder(PaymentOrder order);
	
}
