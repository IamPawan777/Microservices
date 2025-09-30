package com.registory.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.registory.entity.UserInformation;
import com.registory.repository.UserRepository;

@Service
public class UserService {
	
	@Autowired
	UserRepository userRepository;

	public String createUser(UserInformation userInfo) {
		userRepository.save(userInfo);
		return "User Created Successfully";
	}

	
	public UserInformation getUser(String email) {
		return userRepository.findById(email).get();
	}

}
