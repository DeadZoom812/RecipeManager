package org.example.recipesmanager.repository;

import org.example.recipesmanager.model.ShoppingList;
import org.example.recipesmanager.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ShoppingListRepository extends JpaRepository<ShoppingList, Integer> {
    List<ShoppingList> findByUser(User user);
    void deleteByUser(User user);
    Optional<ShoppingList> findByUserAndName(User user, String name);
    void deleteByIdAndUser(Integer id, User user);
}
