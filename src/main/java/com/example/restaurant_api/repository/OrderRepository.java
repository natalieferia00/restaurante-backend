package com.example.restaurant_api.repository;

import com.example.restaurant_api.model.Order;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface OrderRepository extends MongoRepository<Order, String> {

    // Método para obtener todas las órdenes que NO estén en estado "Pagada"
    List<Order> findByStatusIsNot(String status);
}