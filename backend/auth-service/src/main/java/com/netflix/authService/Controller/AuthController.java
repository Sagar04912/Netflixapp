package com.netflix.authService.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.netflix.authService.model.AuthUser;
import com.netflix.authService.service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {
	
	@Autowired
    private AuthService service;
	
	@PostMapping("/register")
	public String register(@RequestBody AuthUser user) {
		return service.register(user);
	}
	
	@PostMapping("/login")
	public String login(@RequestBody AuthUser user) {
		return service.login(user.getUsername(), user.getPassword());
	}
}
