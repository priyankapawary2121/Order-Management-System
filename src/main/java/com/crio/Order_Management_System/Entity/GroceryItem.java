package com.crio.Order_Management_System.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@AllArgsConstructor
@Data
@NoArgsConstructor
@Document(collection = "grocery_items")
public class GroceryItem {
    @Id
    private String id;
    private String name;
    private String category;
    private Double price;
    private Integer quantity;
}
