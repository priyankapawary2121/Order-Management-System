package com.crio.Order_Management_System.Repository;



import com.crio.Order_Management_System.Entity.Customer;
import org.springframework.data.mongodb.repository.MongoRepository;


public interface CustomerRepository extends MongoRepository<Customer, String> {}
