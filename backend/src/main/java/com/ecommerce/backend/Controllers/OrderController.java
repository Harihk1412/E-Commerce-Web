package com.ecommerce.backend.Controllers;

import com.ecommerce.backend.model.Order;
import com.ecommerce.backend.Repository.OrderRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin("*")
public class OrderController {

    private final OrderRepository repo;

    public OrderController(OrderRepository repo){
        this.repo = repo;
    }

    @PostMapping
    public Order placeOrder(@RequestBody Order order){
        return repo.save(order);
    }

    @GetMapping("/{userId}")
    public List<Order> userOrders(@PathVariable String userId){
        return repo.findAll().stream().filter(o -> o.getUserId().equals(userId)).toList();
    }
}
