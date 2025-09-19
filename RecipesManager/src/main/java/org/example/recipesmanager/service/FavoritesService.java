package org.example.recipesmanager.service;

import org.example.recipesmanager.model.Favorites;
import org.example.recipesmanager.model.Recipe;
import org.example.recipesmanager.model.User;
import org.example.recipesmanager.repository.FavoritesRepository;
import org.example.recipesmanager.repository.RecipeRepository;
import org.example.recipesmanager.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FavoritesService {

    private final FavoritesRepository favoritesRepository;
    private final UserRepository userRepository;
    private final RecipeRepository recipeRepository;

    public FavoritesService(FavoritesRepository favoritesRepository,
                            UserRepository userRepository,
                            RecipeRepository recipeRepository) {
        this.favoritesRepository = favoritesRepository;
        this.userRepository = userRepository;
        this.recipeRepository = recipeRepository;
    }

    @Transactional
    public void addToFavorites(Integer userId, Integer recipeId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Recipe recipe = recipeRepository.findById(recipeId)
                .orElseThrow(() -> new RuntimeException("Recipe not found"));

        Favorites favorites = favoritesRepository.findByUser(user);
        if (favorites == null) {
            favorites = new Favorites();
            favorites.setUser(user);
        }

        if (!favorites.getRecipe().contains(recipe)) {
            favorites.getRecipe().add(recipe);
            favoritesRepository.save(favorites);
        }
    }

    @Transactional
    public void removeFromFavorites(Integer userId, Integer recipeId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Recipe recipe = recipeRepository.findById(recipeId)
                .orElseThrow(() -> new RuntimeException("Recipe not found"));

        Favorites favorites = favoritesRepository.findByUser(user);
        if (favorites != null && favorites.getRecipe().contains(recipe)) {
            favorites.getRecipe().remove(recipe);
            favoritesRepository.save(favorites);
        }
    }

    @Transactional(readOnly = true)
    public List<Recipe> getFavorites(Integer userId) {
        Favorites favorites = favoritesRepository.findByUser(
                userRepository.findById(userId)
                        .orElseThrow(() -> new RuntimeException("User not found"))
        );

        return favorites != null ?
                favorites.getRecipe().stream().collect(Collectors.toList()) :
                List.of();
    }

    public boolean isRecipeInFavorites(Integer userId, Integer recipeId) {
        return favoritesRepository.isRecipeInFavorites(userId, recipeId);
    }
}
