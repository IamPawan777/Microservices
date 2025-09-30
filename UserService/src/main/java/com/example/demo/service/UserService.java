package com.example.demo.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.demo.entity.Hotel;
import com.example.demo.entity.Rating;
import com.example.demo.entity.User;
import com.example.demo.exception.ResourceNotFountException;
import com.example.demo.feignClient.HotelService;
import com.example.demo.repository.UserRepository;

@Service
public class UserService implements UserServiceInterface {
	
	Logger logger = LoggerFactory.getLogger(UserService.class);
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	RestTemplate restTemplate;
	
	@Autowired
	private HotelService hotelService;

	@Override
	public User saveUser(User user) {		
		String rand = UUID.randomUUID().toString();
		user.setUserId(rand);
		
		return userRepository.save(user);
	}

	
	
	@Override
	public List<User> getAllUser() {
		List<User> all = userRepository.findAll();
		return all;
	}
	
	

	@Override
	public User getUser(String userId) {
		User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFountException("UserId Not found on server: "+userId));
//		 fetch rating...
		Rating[] userRating = restTemplate.getForObject("http://RATINGSERVICE/ratings/users/"+user.getUserId(), Rating[].class);
		List<Rating> list = Arrays.stream(userRating).toList();
		
		
		List<Rating> ratingList = list.stream().map(rating -> {
			Hotel hotel = hotelService.getHotel(rating.getHotelId());
		    rating.setHotel(hotel);								
		    return rating;
		}).toList();	
		
		user.setRatings(ratingList);
		
		return user;
	}



}
