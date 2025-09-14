package com.mcpg.transaction_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TransactionController {


	@GetMapping
	public String hello() {
		return "hello world from transaction";
	}
	

}
