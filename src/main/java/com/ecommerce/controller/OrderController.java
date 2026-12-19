package com.ecommerce.controller;
import com.ecommerce.dto.PlaceOrderRequest; import com.ecommerce.entity.CustomerOrder; import com.ecommerce.service.OrderService; import jakarta.validation.Valid; import org.springframework.http.ResponseEntity; import org.springframework.web.bind.annotation.*; import java.net.URI; import java.util.List;
@RestController @RequestMapping("/api/orders") public class OrderController {
 private final OrderService service; public OrderController(OrderService service){this.service=service;}
 @PostMapping public ResponseEntity<CustomerOrder> placeOrder(@Valid @RequestBody PlaceOrderRequest request){CustomerOrder o=service.placeOrder(request);return ResponseEntity.created(URI.create("/api/orders/"+o.getId())).body(o);}
 @GetMapping("/user/{userId}") public ResponseEntity<List<CustomerOrder>> getOrdersForUser(@PathVariable Long userId){return ResponseEntity.ok(service.getOrdersForUser(userId));}
}
