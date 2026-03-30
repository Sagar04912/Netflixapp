package com.netflix.authService.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.netflix.authService.model.AuthUser;
import com.netflix.authService.repository.AuthUserRepository;
import com.netflix.authService.security.JwtUtil;

@Service
public class AuthService {
	
	@Autowired
	private AuthUserRepository authUserRepository;
	
	@Autowired
	private JwtUtil jwtUtil;
	
	public String register(AuthUser user) {
		 user.setPassword(new BCryptPasswordEncoder().encode(user.getPassword()));
		 authUserRepository.save(user);
	        return "User registered";
	}
	
	public String login(String username, String password) {
		AuthUser user = authUserRepository.findByUsername(username)
				.orElseThrow(() -> new RuntimeException("User not found"));
		
		if( new BCryptPasswordEncoder().matches(password, user.getPassword())) {
			return jwtUtil.generateToken(user.getUsername(), user.getRole());
		}else {
			throw new RuntimeException("Invalid Credentials");
		}
	}

}
