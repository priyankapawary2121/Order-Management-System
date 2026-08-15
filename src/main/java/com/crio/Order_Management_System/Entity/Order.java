package com.crio.Order_Management_System.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "orders")
public class Order {

    @Id
    private String id;
    private Customer customer;  // Embedded customer object
    private List<GroceryItem> items;// Embedded grocery items list
    private LocalDate orderDate;
    private Double totalPrice;
}
