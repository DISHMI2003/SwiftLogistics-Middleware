package com.swiftlogistics.ros.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/route")
public class RouteController {

    // Dummy request body example
    static class RouteRequest {
        public List<String> addresses;
        public String vehicleId;  // optional
        public int maxStops;
    }

    // Dummy response
    static class RouteResponse {
        public String optimizedRoute;
        public double estimatedTimeHours;
        public List<String> routeOrder;
        public String message;

        public RouteResponse(String optimizedRoute, double estimatedTimeHours, List<String> routeOrder, String message) {
            this.optimizedRoute = optimizedRoute;
            this.estimatedTimeHours = estimatedTimeHours;
            this.routeOrder = routeOrder;
            this.message = message;
        }
    }

    @PostMapping("/optimize")
    public ResponseEntity<RouteResponse> optimizeRoute(@RequestBody RouteRequest request) {
        if (request.addresses == null || request.addresses.isEmpty()) {
            return ResponseEntity.badRequest().body(new RouteResponse(null, 0, null, "No addresses provided"));
        }

        // Dummy logic: just reverse the list or shuffle for "optimization"
        List<String> optimized = new ArrayList<>(request.addresses);
        Collections.reverse(optimized);  // Simple mock optimization

        double time = request.addresses.size() * 0.5;  // 30 min per stop mock

        RouteResponse response = new RouteResponse(
            "Optimized route from depot to " + optimized.get(optimized.size() - 1),
            time,
            optimized,
            "Mock ROS: Route calculated successfully"
        );

        return ResponseEntity.ok(response);
    }

    // Optional GET for health check
    @GetMapping("/health")
    public String health() {
        return "ROS Mock is healthy!";
    }
}