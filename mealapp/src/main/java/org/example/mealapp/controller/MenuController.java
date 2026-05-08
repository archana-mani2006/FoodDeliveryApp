package org.example.mealapp.controller;

import org.example.mealapp.entity.MenuItem;
import org.example.mealapp.repository.MenuItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/menu")
@CrossOrigin(origins = "*")
public class MenuController {

    @Autowired
    private MenuItemRepository menuItemRepository;

    @GetMapping
    public List<MenuItem> getAllItems() {
        return menuItemRepository.findAll();
    }

    @GetMapping("/category/{category}")
    public List<MenuItem> getByCategory(@PathVariable String category) {
        return menuItemRepository.findByCategory(category);
    }

    @GetMapping("/{id}")
    public MenuItem getItem(@PathVariable Long id) {
        return menuItemRepository.findById(id).orElse(null);
    }
}