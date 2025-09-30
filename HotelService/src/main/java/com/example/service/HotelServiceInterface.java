package com.example.service;

import java.util.List;

import com.example.entity.Hotel;

public interface HotelServiceInterface {

	Hotel create(Hotel hotel);
	List<Hotel> getAll();
	Hotel getById(String id);
}
