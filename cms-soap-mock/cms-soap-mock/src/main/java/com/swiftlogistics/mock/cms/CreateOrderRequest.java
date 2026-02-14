package com.swiftlogistics.mock.cms;

import java.util.List;
import lombok.Data;

@Data
public class CreateOrderRequest {
    private String clientId;
    private List<String> items;
    private String deliveryAddress;
}