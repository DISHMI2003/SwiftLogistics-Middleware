package com.swiftlogistics.mock.cms;

import lombok.Data;

@Data
public class CreateOrderResponse {
    private String orderId;
    private String status;
}