package com.example.demo.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

@Entity
public class User {
	@Id
	@Column(name = "ID")
	private String userId;
	
	private String name;
	private String email;
	private String abount;
	
	@Transient
	private List<Rating> ratings = new ArrayList<>();
	
}
