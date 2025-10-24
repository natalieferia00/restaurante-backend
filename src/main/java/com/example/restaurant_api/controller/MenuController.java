package com.example.restaurant_api.controller;

import com.example.restaurant_api.model.Item;
import com.example.restaurant_api.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/menu")
public class MenuController {

    @Autowired
    private ItemRepository itemRepository;

    // GET /api/menu
    @GetMapping
    public List<Item> getAvailableMenu() {
        return itemRepository.findByIsAvailable(true);
    }

    // POST /api/menu
    @PostMapping
    public Item createMenuItem(@RequestBody Item item) {
        return itemRepository.save(item);
    }
}