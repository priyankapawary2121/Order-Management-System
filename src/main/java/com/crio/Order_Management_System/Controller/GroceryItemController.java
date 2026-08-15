package com.crio.Order_Management_System.Controller;

import com.crio.Order_Management_System.Entity.GroceryItem;
import com.crio.Order_Management_System.Repository.GroceryItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/grocery-items")
public class GroceryItemController {

    @Autowired
    private GroceryItemRepository itemRepo;

    // GET all items
    @GetMapping
    public List<GroceryItem> getAllItems() {
        return itemRepo.findAll();
    }

    // GET item by ID
    @GetMapping("/{id}")
    public ResponseEntity<GroceryItem> getItemById(@PathVariable String id) {
        return itemRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // CREATE new item
    @PostMapping
    public GroceryItem createItem(@RequestBody GroceryItem item) {
        return itemRepo.save(item);
    }

    // UPDATE item by ID
    @PutMapping("/{id}")
    public ResponseEntity<GroceryItem> updateItem(@PathVariable String id, @RequestBody GroceryItem item) {
        return itemRepo.findById(id).map(existing -> {
            existing.setName(item.getName());
            existing.setCategory(item.getCategory());
            existing.setPrice(item.getPrice());
            existing.setQuantity(item.getQuantity());
            return ResponseEntity.ok(itemRepo.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    // DELETE item by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable String id) {
        if (!itemRepo.existsById(id)) return ResponseEntity.notFound().build();
        itemRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

