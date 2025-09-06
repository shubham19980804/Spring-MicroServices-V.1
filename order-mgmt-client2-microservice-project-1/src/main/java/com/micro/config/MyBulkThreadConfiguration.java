package com.micro.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Configuration;

import io.github.resilience4j.bulkhead.autoconfigure.ThreadPoolBulkheadProperties;

@Configuration
public class MyBulkThreadConfiguration {

   @Autowired
      public void threadPoolBulkheadRegistry(@Qualifier("resilience4j.thread-pool-bulkhead-io.github.resilience4j.bulkhead.autoconfigure.ThreadPoolBulkheadProperties") 
       ThreadPoolBulkheadProperties properties) {
       // Your code here
   }
}