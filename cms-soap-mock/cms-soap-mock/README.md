# Mock CMS SOAP Server – SwiftLogistics Assignment

This is a simple mock for the **Client Management System (CMS)** using SOAP/XML web services.  
It simulates receiving order creation requests from the middleware (Apache Camel) and returns a fake order ID.

Used for the Middleware Architecture assignment (SCS2314) – SwiftTrack prototype.

## Features
- SOAP endpoint: `/ws`  
- Operation: `CreateOrder` (takes clientId, items, deliveryAddress)  
- Returns fake order ID and status  
- WSDL available at: `http://localhost:8085/ws/cms.wsdl`

## Technologies
- Spring Boot 3.x / 4.x
- Spring Web Services
- Java 17 / 21
- Maven (with wrapper)

## Prerequisites
- Java 17 or 21 installed
- Maven (or use included wrapper `mvnw`)
- VS Code / IntelliJ / Eclipse (recommended: VS Code with Java Extension Pack)

## How to Run

1. **Clone or open the project**
   ```bash
   # If using git (optional)
   git clone <your-repo-url>
   cd cms-soap-mock