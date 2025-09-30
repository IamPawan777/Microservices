package com.registory.entity;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class OrderInformation {
//	@Id
	private String emailId;
	private List<ProductDetails> productInfo;
	
	private Double totalAmount;
}
