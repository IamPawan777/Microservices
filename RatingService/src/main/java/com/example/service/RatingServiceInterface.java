package com.example.service;

import java.util.List;

import com.example.entity.Rating;

public interface RatingServiceInterface {
	Rating creting(Rating rating);
	
	List<Rating> getAll();
	
	List<Rating> getRatingByUserId(String userId);
	
	List<Rating> getRatingByHotelId(String hotelId);
}
