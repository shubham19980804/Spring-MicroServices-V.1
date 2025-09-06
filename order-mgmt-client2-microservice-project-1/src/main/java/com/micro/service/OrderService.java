package com.micro.service;

import org.springframework.amqp.core.*;
import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.*;

import com.lib.model.Order;
import com.micro.repository.OrderRepository;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private AmqpTemplate amqpTemplate;

    private String exchange = "order-exchange";
    private String routingKey = "order.routingkey";

    public Order saveOrder(Order order) {
        Order savedOrder = orderRepository.save(order);
        publishOrderEvent(savedOrder);
        return savedOrder;
    }

    public void publishOrderEvent(Order order) {
        amqpTemplate.convertAndSend(exchange, routingKey, order);
        System.out.println("Order event published: " + order);
    }
}
