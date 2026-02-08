package com.swiftlogistics.orderservice.routes;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class OrderRoute extends RouteBuilder {

    @Override
    public void configure() throws Exception {

        // This route is called from OrderController via "direct:processOrder"
        from("direct:processOrder")
            .log("Member 1 - Camel START: Received order JSON: ${body}")

            // Step 1: Simulate SOAP call to CMS (mock response for now)
            .setBody(simple("Mock SOAP response from CMS: Order accepted - ${body}"))
            .log("Member 1 - Mock SOAP response: ${body}")

            // Step 2: Later we add Kafka publish here

            .setBody(simple("Order fully processed by Camel - ${body}"))
            .log("Member 1 - Camel END: Finished processing");
    }
}