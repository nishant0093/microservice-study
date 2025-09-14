package com.mcpg.payment_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PaymentServiceController {


	@GetMapping
	public String hello() {
		return "hello world from payment";
	}
	

}
