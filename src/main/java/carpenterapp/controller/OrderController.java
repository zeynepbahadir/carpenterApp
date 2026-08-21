package carpenterapp.controller;

import carpenterapp.dto.OrderDto;
import carpenterapp.service.OrderService;
import carpenterapp.dto.CreateOrderRequest;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public List<OrderDto> getOrdersForUser(@RequestParam Long userId) {
        return orderService.getOrdersForUser(userId);
    }

    @PostMapping
    public OrderDto createOrder(@RequestBody CreateOrderRequest orderRequest) {
        return orderService.createOrder(orderRequest.getUserId(), orderRequest.getPrice());
    }
}
