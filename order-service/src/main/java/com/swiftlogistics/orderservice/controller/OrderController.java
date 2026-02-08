package com.swiftlogistics.orderservice.controller;

import org.apache.camel.ProducerTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private ProducerTemplate producerTemplate;  // Camel producer

    @PostMapping
    public ResponseEntity<String> submitOrder(@RequestBody String orderJson) {
        // Send the JSON to Camel route
        String camelResult = producerTemplate.requestBody("direct:processOrder", orderJson, String.class);
        return ResponseEntity.ok(camelResult);
    }
}