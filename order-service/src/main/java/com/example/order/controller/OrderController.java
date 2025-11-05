package com.example.order.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Map;
@RestController
public class OrderController {
  @GetMapping("/orders")
  public List<Map<String, Object>> getOrders() {
    return List.of(
      Map.of("orderId", "ORD-1001", "userId", 1, "amount", 199.99),
      Map.of("orderId", "ORD-1002", "userId", 2, "amount", 49.50)
    );
  }
}