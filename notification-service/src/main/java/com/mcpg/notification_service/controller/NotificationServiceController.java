package com.mcpg.notification_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NotificationServiceController {


	@GetMapping
	public String hello() {
		return "hello world from Notification";
	}
	

}
