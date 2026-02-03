package com.swiftlogistics.orderservice.routes;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class HelloRoute extends RouteBuilder {

    @Override
    public void configure() {

        from("timer:hello?period=5000")
            .routeId("hello-route")
            .log("Hello from Apache Camel 🚚");
    }
}
