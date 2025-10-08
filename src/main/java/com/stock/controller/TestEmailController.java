package com.stock.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.stock.service.EmailService;

@RestController
@RequestMapping("/test")
public class TestEmailController {

    @Autowired
    private EmailService emailService;

    @GetMapping("/send")
    public String sendTestMail() {
        try {
            emailService.sendVerificationOtpEmail("vedantb188@gmail.com", "123456");
            return "Email sent!";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}
