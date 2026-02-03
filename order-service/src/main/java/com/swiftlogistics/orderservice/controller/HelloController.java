package com.swiftlogistics.orderservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String home() {
        return "Order Service is running 🚀";
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello from Swift Logistics!";
    }
}
