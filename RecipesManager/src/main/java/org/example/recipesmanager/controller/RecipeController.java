package org.example.recipesmanager.controller;

import org.example.recipesmanager.DTO.*;
import org.example.recipesmanager.model.Recipe;
import org.example.recipesmanager.model.RecipeStatus;
import org.example.recipesmanager.model.User;
import org.example.recipesmanager.repository.RecipeRepository;
import org.example.recipesmanager.repository.UserRepository;
import org.example.recipesmanager.service.RecipeService;
import org.hibernate.Hibernate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/api")
public class RecipeController {
    private final RecipeService recipeService;
    @Autowired
    private final RecipeRepository recipeRepository;

    private final UserRepository userRepository;


    public RecipeController(RecipeService recipeService, RecipeRepository recipeRepository, UserRepository userRepository) {
        this.recipeService = recipeService;
        this.recipeRepository = recipeRepository;
        this.userRepository = userRepository;
    }

    @GetMapping("/recipes")
    public ResponseEntity<List<RecipeDetailsDTO>> getAllRecipes() {
        List<Recipe> recipes = recipeRepository.findAllApproved();

        List<RecipeDetailsDTO> recipeDTOs = recipes.stream()
                .map(recipe -> {
                    RecipeDetailsDTO dto = new RecipeDetailsDTO();
                    dto.setId(recipe.getId());
                    dto.setTitle(recipe.getTitle());
                    dto.setDescription(recipe.getDescription());
                    dto.setCook_time(recipe.getCook_time());
                    dto.setImageName(recipe.getImageName());
                    if(recipe.getAuthor() != null) {
                        dto.setAuthorUsername(recipe.getAuthor().getUsername());
                    }
                    return dto;
                })
                .collect(Collectors.toList());

        return ResponseEntity.ok(recipeDTOs);
    }

    @GetMapping("/recipes/{id}")
    public ResponseEntity<RecipeDetailsDTO> getRecipeDetails(@PathVariable Integer id) {
        return recipeRepository.findById(id)
                .map(recipe -> {
                    Hibernate.initialize(recipe.getIngredients());
                    Hibernate.initialize(recipe.getSteps());

                    RecipeDetailsDTO dto = new RecipeDetailsDTO();
                    dto.setId(recipe.getId());
                    dto.setTitle(recipe.getTitle());
                    dto.setDescription(recipe.getDescription());
                    dto.setCook_time(recipe.getCook_time());
                    dto.setImageName(recipe.getImageName());
                    if(recipe.getAuthor() != null) {
                        dto.setAuthorUsername(recipe.getAuthor().getUsername());
                    }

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

                    return ResponseEntity.ok(dto);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/search")
    public ResponseEntity<List<RecipeDetailsDTO>> searchRecipes(
            @RequestBody RecipeSearchDTO searchDTO) {
        List<RecipeDetailsDTO> recipes = recipeService.searchRecipes(searchDTO);
        return ResponseEntity.ok(recipes);
    }

    @PostMapping(value = "/recipes", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Recipe> createRecipe(
            @ModelAttribute RecipeCreateDTO recipeDTO,
            Authentication authentication) throws IOException {

        User author = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Recipe createdRecipe = recipeService.createRecipe(recipeDTO, author);
        return ResponseEntity.ok(createdRecipe);
    }

    @GetMapping("/recipes/pending")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<RecipeDetailsDTO>> getPendingRecipes() {
        List<Recipe> pendingRecipes = recipeService.getRecipesByStatus(RecipeStatus.PENDING);

        List<RecipeDetailsDTO> dtos = pendingRecipes.stream()
                .map(recipe -> {
                    RecipeDetailsDTO dto = new RecipeDetailsDTO();
                    dto.setId(recipe.getId());
                    dto.setTitle(recipe.getTitle());
                    dto.setDescription(recipe.getDescription());
                    dto.setCook_time(recipe.getCook_time());
                    dto.setImageName(recipe.getImageName());

                    if (recipe.getAuthor() != null) {
                        dto.setAuthorUsername(recipe.getAuthor().getUsername());
                    }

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

    @PutMapping("/recipes/{id}/approve")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> approveRecipe(@PathVariable Integer id) {
        recipeService.updateRecipeStatus(id, RecipeStatus.APPROVED);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/recipes/{id}/reject")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> rejectRecipe(@PathVariable Integer id) {
        recipeService.updateRecipeStatus(id, RecipeStatus.REJECTED);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/recipes/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteRecipe(@PathVariable Integer id) {
        recipeService.deleteRecipe(id);
        return ResponseEntity.noContent().build();
    }
}
