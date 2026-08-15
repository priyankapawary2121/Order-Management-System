package com.crio.Order_Management_System.Controller;

import com.crio.Order_Management_System.Entity.Customer;
import com.crio.Order_Management_System.Repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    @Autowired
    private CustomerRepository repo;

    @GetMapping
    public List<Customer> getAll() { return repo.findAll(); }
    @GetMapping("/{id}") public ResponseEntity<Customer> getById(@PathVariable String id) {
        return repo.findById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @PostMapping
    public Customer create(@RequestBody Customer c) { return repo.save(c); }
    @PutMapping("/{id}") public ResponseEntity<Customer> update(@PathVariable String id, @RequestBody Customer c) {
        return repo.findById(id).map(existing -> {
            existing.setName(c.getName());
            existing.setEmail(c.getEmail());
            existing.setAddress(c.getAddress());
            existing.setPhone(c.getPhone());
            return ResponseEntity.ok(repo.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable String id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}