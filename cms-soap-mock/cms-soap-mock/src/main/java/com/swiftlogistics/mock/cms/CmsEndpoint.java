package com.swiftlogistics.mock.cms;

import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import jakarta.xml.bind.JAXBElement;
import javax.xml.namespace.QName;

@Endpoint
public class CmsEndpoint {

    private static final String NAMESPACE_URI = "http://swiftlogistics.com/cms";

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "CreateOrderRequest")
    @ResponsePayload
    public JAXBElement<CreateOrderResponse> createOrder(@RequestPayload JAXBElement<CreateOrderRequest> request) {

        CreateOrderRequest req = request.getValue();

        // Simple fake response
        CreateOrderResponse response = new CreateOrderResponse();
        response.setOrderId("ORD-" + System.currentTimeMillis());
        response.setStatus("Created Successfully");

        // Log for testing
        System.out.println("Mock CMS received order for client: " + req.getClientId());

        // Wrap in JAXBElement (required for SOAP response)
        QName qName = new QName(NAMESPACE_URI, "CreateOrderResponse");
        return new JAXBElement<>(qName, CreateOrderResponse.class, response);
    }
}