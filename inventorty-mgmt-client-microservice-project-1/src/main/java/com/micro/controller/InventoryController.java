package com.micro.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class InventoryController {

	
	public List<String> getBooks(){
		return Arrays.asList("spring Boot","java","Advanced java");
	}
}
