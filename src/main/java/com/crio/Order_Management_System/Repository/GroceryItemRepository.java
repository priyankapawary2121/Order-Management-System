package com.crio.Order_Management_System.Repository;

import com.crio.Order_Management_System.Entity.GroceryItem;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface GroceryItemRepository extends MongoRepository<GroceryItem, String> {}
