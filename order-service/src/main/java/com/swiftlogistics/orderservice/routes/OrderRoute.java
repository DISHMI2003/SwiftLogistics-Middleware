package com.swiftlogistics.orderservice.routes;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class OrderRoute extends RouteBuilder {

    @Override
    public void configure() throws Exception {
from("direct:processOrder")
    .log("Member 1 - Camel received order JSON: ${body}")

    // Safe mapping - assume body is JSON string
.process(exchange -> {
    // Get the body as STRING (not Map) - this fixes the null crash
    String jsonBody = exchange.getIn().getBody(String.class);
    
    if (jsonBody == null || jsonBody.isEmpty()) {
        exchange.getIn().setBody("Error: No order data received");
        return;
    }

    // Very simple way to get customer and item (we improve later)
    String customer = "Safiya";  // temporary - change to real later
    String item = "Watch";       // temporary

    // Try to find real values from JSON string
    if (jsonBody.contains("\"customer\"")) {
        String[] parts = jsonBody.split("\"customer\":\"");
        if (parts.length > 1) {
            customer = parts[1].split("\"")[0];
        }
    }
    if (jsonBody.contains("\"item\"")) {
        String[] parts = jsonBody.split("\"item\":\"");
        if (parts.length > 1) {
            item = parts[1].split("\"")[0];
        }
    }

    String clientId = "CLI-" + customer.replace(" ", "");
    String deliveryAddress = "No 123, Colombo 07, Sri Lanka"; // change if you want

    // Build correct SOAP XML (exactly matches WSDL)
    String soapRequest = """
        <soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
            <soap:Body>
                <CreateOrderRequest xmlns="http://swiftlogistics.com/cms">
                    <clientId>%s</clientId>
                    <items>%s</items>
                    <deliveryAddress>%s</deliveryAddress>
                </CreateOrderRequest>
            </soap:Body>
        </soap:Envelope>
        """.formatted(clientId, item, deliveryAddress);

    exchange.getIn().setBody(soapRequest);
    
    // Important headers
    exchange.getIn().setHeader("Content-Type", "text/xml; charset=UTF-8");
    exchange.getIn().setHeader("SOAPAction", "");
})

.to("cxf:http://localhost:8085/ws?wsdlURL=http://localhost:8085/ws/cms.wsdl&dataFormat=MESSAGE&loggingFeatureEnabled=true")    .log("Member 1 - Real SOAP response from CMS mock: ${body}")
.log("Member 1 - Real SOAP response from CMS mock: ${body}")
.convertBodyTo(String.class)                      // convert InputStreamCache → String
.marshal().json()                                 // convert SOAP response (XML) → JSON string
    .to("kafka:order-created?brokers=localhost:9092") // send to Kafka
    .log("Member 1 - Published order to Kafka topic order-created")

    .setBody(simple("Order processed via real SOAP and published to Kafka"))
    .log("Member 1 - Camel finished processing");
    }
}