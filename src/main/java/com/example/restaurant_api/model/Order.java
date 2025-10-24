package com.example.restaurant_api.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;
import java.util.List;

@Data
@Document(collection = "orders")
public class Order {

    @Id
    private String id;
    private int tableNumber;
    private List<OrderItem> items;
    private double totalAmount;
    private String status = "Pendiente";
    private Date createdAt = new Date();

    // Clase interna para los ítems de la orden
    @Data
    public static class OrderItem {
        private String itemId;
        private String name;
        private int quantity;
        private double price;
    }
}