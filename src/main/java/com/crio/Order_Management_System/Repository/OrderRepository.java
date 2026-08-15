package com.crio.Order_Management_System.Repository;

import com.crio.Order_Management_System.Entity.Order;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface OrderRepository extends MongoRepository<Order, String> {
}
