package com.registory.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.registory.entity.UserInformation;
import com.registory.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {
	
	@Autowired
	UserService userService;
	
	@PostMapping("/create")
	public String createUser(@RequestBody UserInformation userInfo) {
		return userService.createUser(userInfo);
	}
	
	@GetMapping("/{email}")
	public UserInformation getUser(@PathVariable String email) {
		return userService.getUser(email);
	}
}
