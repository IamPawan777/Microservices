package com.registory.controller;

import java.util.List;

import org.slf4j.Logger;
//import org.apache.logging.log4j.Logger;
//import org.apache.logging.log4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.registory.entity.NetBankingInfo;

@RestController
@RequestMapping("/payments")
public class PaymentController {

	Logger logger = LoggerFactory.getLogger(PaymentController.class);
	
	@GetMapping("/options")
	public List<String> getAllPayment(){
		logger.info("Request for payment option"); 
		return List.of("UPI", "Not Banking", "Credit Card", "Debit Card");
	}
	
	@PostMapping("/netBanking")
	public String netBanking(@RequestBody NetBankingInfo netBankingInfo){
		logger.info("Request for Net Bamking option");
		return "NetBamking Successfully";
	}

}
