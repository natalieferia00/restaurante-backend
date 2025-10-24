package com.example.restaurant_api.repository;

import com.example.restaurant_api.model.Item;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface ItemRepository extends MongoRepository<Item, String> {


    List<Item> findByIsAvailable(boolean isAvailable);
}