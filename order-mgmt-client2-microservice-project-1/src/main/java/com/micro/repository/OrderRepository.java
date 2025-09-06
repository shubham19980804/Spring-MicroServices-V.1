package com.micro.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.micro.model.Order;

public interface OrderRepository extends JpaRepository<Order, String >{

	com.lib.model.Order save(com.lib.model.Order order);

}
