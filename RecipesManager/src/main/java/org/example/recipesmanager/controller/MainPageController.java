package org.example.recipesmanager.controller;

import org.example.recipesmanager.model.Recipe;
import org.example.recipesmanager.repository.RecipeRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class MainPageController {
    private final RecipeRepository recipeRepository;

    public MainPageController(RecipeRepository recipeRepository) {
        this.recipeRepository = recipeRepository;
    }

    @GetMapping("/home")
    public ResponseEntity<Map<String, String>> getHomePageData() {
        return ResponseEntity.ok(Map.of(
                "welcomeMessage", "Сервис для управления вашими рецептами",
                "totalRecipes", "150",
                "featuredRecipe", "Паста Карбонара"
        ));
    }

}
