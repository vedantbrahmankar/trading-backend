package com.stock.controller;

import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RestController;
@RestController
public class HomeController {
	@GetMapping
	public String home() {
		return "Welcome To Trading Platform";
	}
	@GetMapping("/api")
	public String secure() {
		return "Welcome To Trading Platform Secure";
	}


}
