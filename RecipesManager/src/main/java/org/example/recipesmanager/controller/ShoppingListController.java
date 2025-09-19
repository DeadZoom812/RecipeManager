package org.example.recipesmanager.controller;


import org.example.recipesmanager.DTO.ShoppingListDTO;
import org.example.recipesmanager.model.ShoppingList;
import org.example.recipesmanager.model.User;
import org.example.recipesmanager.repository.UserRepository;
import org.example.recipesmanager.service.ShoppingListService;
import org.example.recipesmanager.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/shopping-list")
public class ShoppingListController {
    private final ShoppingListService shoppingListService;
    private final UserRepository userRepository;

    public ShoppingListController(ShoppingListService shoppingListService,
                                  UserRepository userRepository) {
        this.shoppingListService = shoppingListService;
        this.userRepository = userRepository;
    }

    @PostMapping
    public ResponseEntity<ShoppingList> addItem(@RequestBody ShoppingListDTO itemDTO,
                                                Authentication authentication) {
        User user = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        ShoppingList item = shoppingListService.addItem(itemDTO, user);
        return ResponseEntity.ok(item);
    }

    @GetMapping
    public ResponseEntity<List<ShoppingList>> getItems(Authentication authentication) {
        User user = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        return ResponseEntity.ok(shoppingListService.getShoppingLists(user));
    }

    @DeleteMapping
    public ResponseEntity<Void> clearShoppingList(Authentication authentication) {
        User user = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
        shoppingListService.clearShoppingLists(user);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Integer id, Authentication authentication) {
        User user = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        shoppingListService.deleteItem(id, user);
        return ResponseEntity.noContent().build();
    }
}
