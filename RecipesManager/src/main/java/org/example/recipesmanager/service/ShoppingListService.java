package org.example.recipesmanager.service;

import jakarta.transaction.Transactional;
import org.example.recipesmanager.DTO.ShoppingListDTO;
import org.example.recipesmanager.model.*;
import org.example.recipesmanager.repository.ShoppingListRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ShoppingListService {
    private final ShoppingListRepository shoppingListRepository;

    public ShoppingListService(ShoppingListRepository shoppingListRepository) {
        this.shoppingListRepository = shoppingListRepository;
    }

    public ShoppingList addItem(ShoppingListDTO itemDTO, User user) {
        Optional<ShoppingList> existingItem = shoppingListRepository
                .findByUserAndName(user, itemDTO.getName());

        if (existingItem.isPresent()) {
            ShoppingList item = existingItem.get();
            item.setWeight(item.getWeight() + itemDTO.getWeight());
            return shoppingListRepository.save(item);
        } else {
            ShoppingList item = new ShoppingList();
            item.setName(itemDTO.getName());
            item.setWeight(itemDTO.getWeight());
            item.setUnit(itemDTO.getUnit());
            item.setCategory(itemDTO.getCategory());
            item.setUser(user);
            return shoppingListRepository.save(item);
        }
    }

    public List<ShoppingList> getShoppingLists(User user) {
        return shoppingListRepository.findByUser(user);
    }

    @Transactional
    public void clearShoppingLists(User user) {
        shoppingListRepository.deleteByUser(user);
    }

    public void deleteItem(Integer id, User user) {
        ShoppingList item = shoppingListRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found"));

        if (!item.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("You can't delete this item");
        }

        shoppingListRepository.delete(item);
    }
}
