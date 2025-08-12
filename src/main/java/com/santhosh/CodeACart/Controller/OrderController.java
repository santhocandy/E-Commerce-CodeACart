package com.santhosh.CodeACart.Controller;


import com.santhosh.CodeACart.Dto.CreateOrderRequest;
import com.santhosh.CodeACart.Dto.OrderCreated;
import com.santhosh.CodeACart.Entity.Order;
import com.santhosh.CodeACart.Service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
	@Autowired
	private OrderService orderService;

    @PostMapping
    public ResponseEntity<?> createOrder(@RequestBody CreateOrderRequest orderRequest) {
        OrderCreated orderResponse = orderService.createOrder(orderRequest);
        return ResponseEntity.ok().body(orderResponse);
    }

	@GetMapping("/{referenceId}")
	public  ResponseEntity<?> getOrder(@PathVariable String referenceId) {
		Order order = orderService.getOrder(referenceId);
		return ResponseEntity.ok().body(order);
	}
}
