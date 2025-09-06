package com.micro;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;


@SpringBootApplication


@EnableFeignClients
public class OrderMgmtClient2project2Application {

	public static void main(String[] args) {
		SpringApplication.run(OrderMgmtClient2project2Application.class, args);
		
	}

}
