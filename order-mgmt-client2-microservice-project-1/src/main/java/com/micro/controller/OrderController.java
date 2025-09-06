package com.micro.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.micro.feign.InventoryClient;
import com.micro.model.Order;
import com.micro.service.OrderMessagePublisher;
import com.micro.service.OrderService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private InventoryClient inventoryClient;
    @Autowired
    private OrderMessagePublisher orderMessagePublisher;
@Autowired
OrderService orderService; 
        @CircuitBreaker(name= "inventoryService", fallbackMethod="inventoryServiceFallback")
    @GetMapping("/place-order")
    public String placeOrder() {
        List<String> books = inventoryClient.getBooks();
        return "Order placed for books: " + books;
    }
        public String inventoryServiceFallback(Throwable t) {
    	return "inventory service is down. Please try again later";
    }
    @PostMapping("/place-order")
    public String placeOrder(@RequestBody Order order) {
        orderMessagePublisher.publishOrderEvent(order);
        return "Order placed: " + order;
    } }


