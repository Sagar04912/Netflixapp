package com.netflix.userService.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.netflix.userService.model.User;
import com.netflix.userService.userService.UserService;

@RestController
@RequestMapping("/admin")
public class UserController {
	 	@Autowired
	    private UserService service;

	    @PostMapping
	    public User createUser(@RequestBody User user) {
	        return service.createUser(user);
	    }

	    @GetMapping("/data")
	    public List<User> getUsers() {
	        return service.getAllUsers();
	    }
}
