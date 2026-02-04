package com.basic.security_spboot.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/demo")
public class DemoController {

	@GetMapping
	@PreAuthorize("hasRole('ADMIN')")
	public String getUsers() {
		return "all users";
	}
	
	@PostMapping
	@PreAuthorize("hasRole('ADMIN')")
	public String saveUser() {
		return "User is saved";
	}
	
	@PostMapping("/register")
	public String registerUser() {
		return "User is registered";
	}
}
