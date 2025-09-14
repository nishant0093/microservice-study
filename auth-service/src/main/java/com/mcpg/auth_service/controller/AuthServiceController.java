package com.mcpg.auth_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthServiceController {

	@GetMapping
	public String hello() {
		return "hello world from auth";
	}
	
}
