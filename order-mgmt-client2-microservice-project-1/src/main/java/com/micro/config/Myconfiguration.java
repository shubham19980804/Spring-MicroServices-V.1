package com.micro.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import io.github.resilience4j.bulkhead.autoconfigure.ThreadPoolBulkheadProperties;

@Configuration
public class Myconfiguration {
    @Bean
    @Primary
    public ThreadPoolBulkheadProperties myPrimaryProperties() {
        return new ThreadPoolBulkheadProperties();
    }
}