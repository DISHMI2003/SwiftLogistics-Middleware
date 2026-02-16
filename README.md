# SwiftLogistics-Middleware
# SwiftLogistics Middleware - Day 8 (Member 1)

## Status
Day 8 complete: Order Service successfully calls Member 2's real CMS SOAP mock.

## Working Flow
- REST POST → `http://localhost:8080/api/orders`
- Camel processes JSON
- SOAP request → `http://localhost:8085/ws`
- Response from mock: fake order ID + "Created Successfully"

## Example Request (Postman)
```json
POST http://localhost:8080/api/orders
Content-Type: application/json

{
  "orderId": 1400,
  "customer": "Safiya",
  "item": "Watch"
}

## Example Response

Order processed via real SOAP: <SOAP-ENV:Envelope ...>
  <orderId>ORD-1771157349601</orderId>
  <status>Created Successfully</status>
</SOAP-ENV:Envelope>


## Console Logs (proof)

textMember 1 - Camel received order JSON: { "orderId": 1400, "customer": "Safiya", "item": "Watch" }
...
Member 1 - Real SOAP response from CMS mock: <SOAP-ENV:Envelope ...><orderId>ORD-1771157349601</orderId><status>Created Successfully</status></SOAP-ENV:Envelope>


## How to Run

1.Mock (keep running):

PowerShell
cd C:\swiftlogistics\cms-soap-mock
.\mvnw.cmd spring-boot:run

2.Order Service:

PowerShellcd C:\swiftlogistics\team-repo\SwiftLogistics-Middleware\order-service
./mvnw spring-boot:run



## Day 9 – Integrate Kafka Publish after Successful SOAP Call

**Objective**  
After successfully calling the real SOAP-based CMS mock service, publish the result (order confirmation) to a Kafka topic named `order-created`.

**Achievements**
- Connected to real SOAP endpoint (`http://localhost:8085/ws`) using Camel CXF component
- Sent properly formatted SOAP request with dynamic `clientId`, `items`, and `deliveryAddress`
- Received valid SOAP response from mock CMS service
- Converted SOAP XML response → JSON
- Successfully published the JSON message to Kafka topic `order-created`
- Full end-to-end flow: REST → SOAP → Kafka now working

**Key Logs (Proof of Success)**
