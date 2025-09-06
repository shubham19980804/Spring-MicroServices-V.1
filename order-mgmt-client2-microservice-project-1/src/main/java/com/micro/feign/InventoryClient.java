package com.micro.feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name="inventory-service", url = "http://localhost:8080")
public interface InventoryClient {

	@GetMapping("/inventory/books")
	List<String> getBooks();
}
