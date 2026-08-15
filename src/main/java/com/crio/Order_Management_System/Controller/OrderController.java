package com.crio.Order_Management_System.Controller;

import com.crio.Order_Management_System.Entity.Order;
import com.crio.Order_Management_System.Repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderRepository orderRepo;

    // GET all orders
    @GetMapping
    public List<Order> getAllOrders() {
        return orderRepo.findAll();
    }

    // GET order by ID
    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable String id) {
        return orderRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // CREATE new order
    @PostMapping
    public Order createOrder(@RequestBody Order order) {
        return orderRepo.save(order);
    }

    // UPDATE order by ID
    @PutMapping("/{id}")
    public ResponseEntity<Order> updateOrder(@PathVariable String id, @RequestBody Order order) {
        return orderRepo.findById(id).map(existing -> {
            existing.setCustomer(order.getCustomer());
            existing.setItems(order.getItems());
            existing.setOrderDate(order.getOrderDate());
            existing.setTotalPrice(order.getTotalPrice());
            return ResponseEntity.ok(orderRepo.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    // DELETE order by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable String id) {
        if (!orderRepo.existsById(id)) return ResponseEntity.notFound().build();
        orderRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
