package com.mcpg.merchant_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MerchantServiceController {


	@GetMapping
	public String hello() {
		return "hello world from merchant";
	}
	

}
