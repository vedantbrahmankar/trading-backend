//package com.stock.controller;

//
//import org.springframework.beans.factory.annotation.Autowired;
//
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestHeader;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.razorpay.RazorpayException;
//import com.stock.domain.PaymentMethod;
//import com.stock.modal.PaymentOrder;
//import com.stock.modal.User;
//import com.stock.response.PaymentResponse;
//import com.stock.service.PaymentService;
//import com.stock.service.UserService;
//import com.stripe.exception.StripeException;
//
//@RestController
//@RequestMapping("/api")
//public class PaymentController {
//	@Autowired
//	private UserService userService;
//	@Autowired
//	private PaymentService paymentService;
//	@PostMapping("/payment/{paymentMethod}/amount/{amount}")
//	public ResponseEntity<PaymentResponse> paymentHandler(
//			@PathVariable PaymentMethod paymentMethod,
//			@PathVariable Long amount,
//			@RequestHeader("Authorization") String jwt)throws Exception,RazorpayException,StripeException{
//		User user=userService.findUserProfileByJwt(jwt);
//		PaymentResponse paymentResponse;
//		PaymentOrder order=paymentService.createOrder(user, amount,paymentMethod);
//		if(paymentMethod.equals(PaymentMethod.RAZORPAY)) {
//			paymentResponse=paymentService.createRazorpaypaymentLing(user, amount);
//		}
//		else {
//			paymentResponse=paymentService.createStripepaymentLing(user, amount, order.getId());
//		}
//		return new ResponseEntity<>(paymentResponse,HttpStatus.CREATED);
//	} 
//
//}
package com.stock.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.razorpay.RazorpayException;
import com.stock.domain.PaymentMethod;
import com.stock.domain.PaymentOrderStatus;
import com.stock.modal.PaymentOrder;
import com.stock.modal.User;
import com.stock.response.PaymentResponse;
import com.stock.service.PaymentService;
import com.stock.service.UserService;
import com.stripe.exception.StripeException;

@RestController
@RequestMapping("/api")
public class PaymentController {

    @Autowired
    private UserService userService;

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/payment/{paymentMethod}/amount/{amount}")
    public ResponseEntity<PaymentResponse> paymentHandler(
            @PathVariable PaymentMethod paymentMethod,
            @PathVariable Long amount,
            @RequestHeader("Authorization") String jwt) throws Exception, RazorpayException, StripeException {

        // Fetch the user profile using JWT token
        User user = userService.findUserProfileByJwt(jwt);
        
        // Create a new PaymentOrder entity
        PaymentOrder order = new PaymentOrder();
        order.setAmount(amount);
        order.setPaymentMethod(paymentMethod);
        order.setStatus(PaymentOrderStatus.PENDING); // Default status is PENDING
        order.setUser(user); // Set the associated user

        // Save the PaymentOrder to the database
        order = paymentService.savePaymentOrder(order);  // Assume savePaymentOrder is a service method to persist it
        
        // Handle the payment process based on the payment method
        PaymentResponse paymentResponse;
        if (paymentMethod.equals(PaymentMethod.RAZORPAY)) {
            paymentResponse = paymentService.createRazorpaypaymentLing(user, amount);
        } else {
            paymentResponse = paymentService.createStripepaymentLing(user, amount, order.getId());
        }

        return new ResponseEntity<>(paymentResponse, HttpStatus.CREATED);
    }
}
