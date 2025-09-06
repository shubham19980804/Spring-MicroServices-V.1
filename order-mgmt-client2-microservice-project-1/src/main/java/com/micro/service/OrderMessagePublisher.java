package com.micro.service;

import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.micro.model.Order;

@Service
public class OrderMessagePublisher {


    @Autowired
    private AmqpTemplate amqpTemplate;

    private String exchange = "order-exchange";
    private String routingKey = "order.routingkey";

    public void publishOrderEvent(Order order) {
        amqpTemplate.convertAndSend(exchange, routingKey, order);
        System.out.println("Order event published: " + order);
    }
}