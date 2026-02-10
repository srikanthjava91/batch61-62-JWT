package com.vcub.jwtapp01.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcub.jwtapp01.model.LoginRequest;
import com.vcub.jwtapp01.utility.JwtUtil;

@RestController
@RequestMapping("/auth")
public class AuthController {

	@PostMapping("/login")
	public String login(@RequestBody LoginRequest request) {

		// Dummy username/password check
		if (request.getUsername().equals("srikanth") && request.getPassword().equals("1234")) {

			String token = JwtUtil.generateToken(request.getUsername());
			return "JWT Token: " + token;
		}

		return "Invalid Credentials";
	}
}
