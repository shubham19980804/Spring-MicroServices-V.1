package com.micro.service;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import com.lib.model.Order;

@Service
	public class OrderEventListener {

	    @RabbitListener(queues = "order-queue")
	    public void handleOrderEvent(Order order) {
	        System.out.println("Received Order Event: " + order);
	        // Business logic to update inventory
	    }
	}

