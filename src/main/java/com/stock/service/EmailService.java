//package com.stock.service;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.mail.MailException;
//
//import org.springframework.mail.MailSendException;
//import org.springframework.mail.javamail.JavaMailSender;
//import org.springframework.mail.javamail.MimeMessageHelper;
//import org.springframework.stereotype.Service;
//
//import jakarta.mail.MessagingException;
//import jakarta.mail.internet.MimeMessage;
//
//@Service
//public class EmailService {
//	@Autowired
//	private JavaMailSender javaMailSender;
//    public void sendVerificationOtpEmail(String email,String otp) throws MessagingException {
//    	MimeMessage mimeMessage=javaMailSender.createMimeMessage();
//    	MimeMessageHelper mimeMessageHelper=new MimeMessageHelper(mimeMessage,"utf-8");
//    	String subject="Verify OTP";
//    	String text="Your Verfication code is"+otp;
//    	mimeMessageHelper.setSubject(subject);
//    	mimeMessageHelper.setText(text);
//    	mimeMessageHelper.setTo(email);
//    	try {
//    		javaMailSender.send(mimeMessage);
//    		
//    	}catch(MailException e) {
//    		throw new MailSendException(e.getMessage()); 
//    	}
//    	
//    }
//}
package com.stock.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.MailException;
import org.springframework.mail.MailSendException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class EmailService {
    @Autowired
    private JavaMailSender javaMailSender;

    public void sendVerificationOtpEmail(String email, String otp) throws MessagingException {
        System.out.println("Preparing to send OTP email to: " + email);
        MimeMessage mimeMessage = javaMailSender.createMimeMessage();
        MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage, "utf-8");

        String subject = "Verify OTP";
        String text = "Your Verification code is " + otp;
        mimeMessageHelper.setSubject(subject);
        mimeMessageHelper.setText(text);
        mimeMessageHelper.setTo(email);

        try {
            javaMailSender.send(mimeMessage);
            System.out.println("OTP email sent successfully to: " + email);
        } catch (MailException e) {
            System.err.println("Failed to send OTP email: " + e.getMessage());
            throw new MailSendException(e.getMessage());
        }
    }
}
