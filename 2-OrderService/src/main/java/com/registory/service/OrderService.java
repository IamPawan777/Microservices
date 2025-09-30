package com.registory.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.registory.Application;
import com.registory.entity.NetBankingInfo;
import com.registory.feignClient.PaymentServiceFeignClient;

@Service
public class OrderService {

    private final Application application;
	
	@Autowired
	PaymentServiceFeignClient client;

    OrderService(Application application) {
        this.application = application;
    }

// 1: way
	public List<String> getAllPaymentOption() {
		//call to payment(producer) service
		String url = "http://localhost:7003/2.paymentservice/payment/payments/options";
		
		RestTemplate restTemplate = new RestTemplate();
		return restTemplate.exchange(url, HttpMethod.GET, null, List.class).getBody();	
	}
	
	
// 2: way
	public List<String> getAllPaymentOptionFeign() {
		System.out.println("All Fetch: Via feign Client");
		return client.getAllPay();
	}

	public String netBankingFeign() {
		NetBankingInfo info = new NetBankingInfo();
		info.setPassword("pawan123");
		info.setUserId("Pawan");
		System.out.println("Netbanking: Via feign Client");
		return client.netBanking(info);
	}

}
