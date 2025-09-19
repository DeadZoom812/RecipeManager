package org.example.recipesmanager.controller;

import jakarta.transaction.Transactional;
import org.example.recipesmanager.DTO.IngredientDTO;
import org.example.recipesmanager.DTO.RecipeDetailsDTO;
import org.example.recipesmanager.DTO.StepsDTO;
import org.example.recipesmanager.model.Favorites;
import org.example.recipesmanager.model.Recipe;
import org.example.recipesmanager.model.User;
import org.example.recipesmanager.repository.FavoritesRepository;
import org.example.recipesmanager.repository.RecipeRepository;
import org.example.recipesmanager.repository.UserRepository;
import org.example.recipesmanager.security.user.SecurityUser;
import org.example.recipesmanager.service.FavoritesService;
import org.hibernate.Hibernate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toList;

@RestController
@RequestMapping("/api/favorites")
public class FavoritesController {

    private final FavoritesService favoritesService;
    private final UserRepository userRepository;
    private final RecipeRepository recipeRepository;
    private final FavoritesRepository favoritesRepository;


    public FavoritesController(FavoritesService favoritesService, UserRepository userRepository, RecipeRepository recipeRepository, FavoritesRepository favoritesRepository) {
        this.favoritesService = favoritesService;
        this.userRepository = userRepository;
        this.recipeRepository = recipeRepository;
        this.favoritesRepository = favoritesRepository;
    }

    @PostMapping("/{recipeId}")
    public ResponseEntity<Void> addToFavorites(
            @PathVariable Integer recipeId,
            Authentication authentication) {
        Integer userId = getCurrentUserId(authentication);
        favoritesService.addToFavorites(userId, recipeId);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{recipeId}")
    public ResponseEntity<Void> removeFromFavorites(
            @PathVariable Integer recipeId,
            @AuthenticationPrincipal SecurityUser securityUser) {

        if (securityUser == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        favoritesService.removeFromFavorites(securityUser.getUser().getId(), recipeId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<RecipeDetailsDTO>> getFavorites(Authentication authentication) {
        Integer userId = getCurrentUserId(authentication);
        List<Recipe> favorites = favoritesService.getFavorites(userId);

        List<RecipeDetailsDTO> dtos = favorites.stream()
                .map(recipe -> {
                    Hibernate.initialize(recipe.getIngredients());
                    Hibernate.initialize(recipe.getSteps());

                    RecipeDetailsDTO dto = new RecipeDetailsDTO();
                    dto.setId(recipe.getId());
                    dto.setTitle(recipe.getTitle());
                    dto.setDescription(recipe.getDescription());
                    dto.setCook_time(recipe.getCook_time());
                    dto.setImageName(recipe.getImageName());

                    dto.setIngredients(recipe.getIngredients().stream()
                            .map(ingredient -> {
                                IngredientDTO ingDto = new IngredientDTO();
                                ingDto.setName(ingredient.getName());
                                ingDto.setWeight(ingredient.getWeight());
                                ingDto.setUnit(ingredient.getUnit().getAbbreviation());
                                ingDto.setCategory(ingredient.getCategory().getAbbreviation_recipe());
                                return ingDto;
                            })
                            .collect(Collectors.toList()));

                    dto.setSteps(recipe.getSteps().stream()
                            .map(step -> {
                                StepsDTO stepDto = new StepsDTO();
                                stepDto.setStepNumber(step.getStep_number());
                                stepDto.setDescription(step.getStep());
                                return stepDto;
                            })
                            .collect(Collectors.toList()));

                    return dto;
                })
                .collect(Collectors.toList());

        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{recipeId}/check")
    public ResponseEntity<Boolean> checkIsFavorite(
            @PathVariable Integer recipeId,
            Authentication authentication) {
        Integer userId = getCurrentUserId(authentication);
        boolean isFavorite = favoritesService.isRecipeInFavorites(userId, recipeId);
        return ResponseEntity.ok(isFavorite);
    }

    private Integer getCurrentUserId(Authentication authentication) {
        return ((org.example.recipesmanager.security.user.SecurityUser) authentication.getPrincipal())
                .getUser().getId();
    }

}
