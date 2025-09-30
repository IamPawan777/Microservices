package com.registory.feignClient;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.registory.entity.NetBankingInfo;



@FeignClient("2-paymentservice")
public interface PaymentServiceFeignClient {
	
	@GetMapping("/payment/payments/options")
	List<String> getAllPay();
	
//	@GetMapping("/options")
//	public List<String> getAllPayment(){
//		logger.info("Request for payment option"); 
//		return List.of("UPI", "Not Banking", "Credit Card", "Debit Card");
//	}
	
	
	@PostMapping("/payment/payments/netBanking")
	public String netBanking(@RequestBody NetBankingInfo netBankingInfo);
	
//	@PostMapping("/netBanking")
//	public String netBanking(@RequestBody NetBankingInfo netBankingInfo){
//		logger.info("Request for Net Bamking option");
//		return "NetBamking Successfully";
//	}
}
