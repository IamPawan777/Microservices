package com.registory.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.registory.entity.OrderInformation;
import com.registory.entity.ProductDetails;
import com.registory.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {
	
	@Autowired
	OrderService orderService;
	
	
	@PostMapping("/create")
	public String createOrder(@RequestBody OrderInformation orderInformation) {
		System.out.println("Order creation request "+orderInformation.getEmailId());
		return "Order Created successfully. Id is-"+UUID.randomUUID();
	}	
	
	@GetMapping("/info/{orderId}")
	public OrderInformation createOrder(@PathVariable String orderId) {
		System.out.println("Order Information:  "+orderId);
		
		return new OrderInformation("Pawaw@gmail.com", List.of(new ProductDetails(1,"IPhone", 100000),
				new ProductDetails(2,"Frizz", 23234), new ProductDetails(3,"Laptop", 30000) ), 9.23);
	}
	
	
// rest template......
	@GetMapping("/payment/options")
	public List<String> getPaymentOption(){
		return orderService.getAllPaymentOption();
	}
	
// feign client.............
	@GetMapping("/payment/options/v2")
	public List<String> getPaymentOptionFeign(){
		return orderService.getAllPaymentOptionFeign();
	}
	
	@GetMapping("/netBankingfeign")
	public String netBankingFeign(){
		return orderService.netBankingFeign();
	}
}
