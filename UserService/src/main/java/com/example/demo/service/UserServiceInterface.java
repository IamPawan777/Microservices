package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.User;

public interface UserServiceInterface {
	
	User saveUser(User user);
	List<User> getAllUser();
	User getUser(String userId);
	
	// delete..
	
	// update...
}
