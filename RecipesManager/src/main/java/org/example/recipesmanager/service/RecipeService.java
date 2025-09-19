package org.example.recipesmanager.service;

import jakarta.transaction.Transactional;
import org.example.recipesmanager.DTO.*;
import org.example.recipesmanager.model.*;
import org.example.recipesmanager.repository.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RecipeService {
    private final RecipeRepository recipeRepository;
    private final IngredientRepository ingredientRepository;
    private final StepsRepository stepsRepository;
    private final ImageUploadService imageUploadService;
    private final CommentsRepository commentsRepository;

    public RecipeService(RecipeRepository recipeRepository, IngredientRepository ingredientRepository,
                         StepsRepository stepsRepository, ImageUploadService imageUploadService, CommentsRepository commentsRepository) {
        this.recipeRepository = recipeRepository;
        this.ingredientRepository = ingredientRepository;
        this.stepsRepository = stepsRepository;
        this.imageUploadService = imageUploadService;
        this.commentsRepository = commentsRepository;
    }

    public RecipeDetailsDTO getRecipeDetails(Integer id) {
        Recipe recipe = recipeRepository.findWithDetailsById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Recipe not found"));

        return mapToDetailsDto(recipe);
    }

    public List<RecipeDetailsDTO> searchRecipes(RecipeSearchDTO searchDTO) {
        List<Recipe> recipes;

        List<String> normalizedIngredients = searchDTO.getIngredients().stream()
                .map(String::trim)
                .map(String::toLowerCase)
                .collect(Collectors.toList());

        if (searchDTO.isStrictSearch()) {
            recipes = recipeRepository.findByAllIngredients(
                    normalizedIngredients,
                    (long) normalizedIngredients.size()
            );
        } else if (searchDTO.isPartialMatch()) {
            recipes = new ArrayList<>();
            for (String ingredient : normalizedIngredients) {
                recipes.addAll(
                        recipeRepository.findByIngredientNameContaining(ingredient)
                );
            }
            recipes = recipes.stream().distinct().collect(Collectors.toList());
        } else {
            recipes = recipeRepository.findByAnyIngredients(normalizedIngredients);
        }

        return recipes.stream()
                .map(this::mapToDetailsDto)
                .collect(Collectors.toList());
    }

    private RecipeDetailsDTO mapToDetailsDto(Recipe recipe) {
        RecipeDetailsDTO dto = new RecipeDetailsDTO();
        dto.setId(recipe.getId());
        dto.setTitle(recipe.getTitle());
        dto.setDescription(recipe.getDescription());
        dto.setCook_time(recipe.getCook_time());
        dto.setImageName(recipe.getImageName());
        dto.setAuthorUsername(recipe.getAuthor() != null ? recipe.getAuthor().getUsername() : "Неизвестный автор");

        dto.setIngredients(recipe.getIngredients().stream()
                .map(this::mapToIngredientDto)
                .collect(Collectors.toList()));

        dto.setSteps(recipe.getSteps().stream()
                .map(this::mapToStepDto)
                .collect(Collectors.toList()));

        return dto;
    }

    private IngredientDTO mapToIngredientDto(Ingredient ingredient) {
        IngredientDTO dto = new IngredientDTO();
        dto.setName(ingredient.getName());
        dto.setWeight(ingredient.getWeight());
        dto.setUnit(ingredient.getUnit().getAbbreviation());
        dto.setCategory(ingredient.getCategory().getAbbreviation_recipe());
        return dto;
    }

    private StepsDTO mapToStepDto(Steps step) {
        StepsDTO dto = new StepsDTO();
        dto.setStepNumber(step.getStep_number());
        dto.setDescription(step.getStep());
        return dto;
    }

    @Transactional
    public Recipe createRecipe(RecipeCreateDTO recipeDTO, User author) throws IOException {
        Recipe recipe = new Recipe();
        recipe.setTitle(recipeDTO.getTitle());
        recipe.setDescription(recipeDTO.getDescription());
        recipe.setCook_time(recipeDTO.getCook_time());
        recipe.setAuthor(author);
        recipe.setStatus(RecipeStatus.PENDING);

        if (recipeDTO.getImage() != null && !recipeDTO.getImage().isEmpty()) {
            String imageName = imageUploadService.storeFile(recipeDTO.getImage());
            recipe.setImageName(imageName);
        }

        Recipe savedRecipe = recipeRepository.save(recipe);

        List<Ingredient> ingredients = recipeDTO.getIngredients().stream()
                .map(ingDto -> {
                    Ingredient ingredient = new Ingredient();
                    ingredient.setName(ingDto.getName());
                    ingredient.setWeight(ingDto.getWeight());
                    ingredient.setUnit(UnitType.valueOf(ingDto.getUnit()));
                    ingredient.setCategory(IngredientCategory.valueOf(ingDto.getCategory()));
                    ingredient.setRecipe(savedRecipe);
                    return ingredient;
                })
                .collect(Collectors.toList());
        ingredientRepository.saveAll(ingredients);

        List<Steps> steps = recipeDTO.getSteps().stream()
                .map(stepDto -> {
                    Steps step = new Steps();
                    step.setStep_number(stepDto.getStepNumber());
                    step.setStep(stepDto.getDescription());
                    step.setRecipe(savedRecipe);
                    return step;
                })
                .collect(Collectors.toList());
        stepsRepository.saveAll(steps);

        return savedRecipe;
    }

    public List<Recipe> getRecipesByStatus(RecipeStatus status) {
        return recipeRepository.findByStatus(status);
    }

    public void updateRecipeStatus(Integer id, RecipeStatus status) {
        Recipe recipe = recipeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Recipe not found"));
        recipe.setStatus(status);
        recipeRepository.save(recipe);
    }
    @Transactional
    public void deleteRecipe(Integer id) {
        Recipe recipe = recipeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Recipe not found"));

        ingredientRepository.deleteByRecipeId(id);
        stepsRepository.deleteByStepsId(id);
        commentsRepository.deleteByCommentId(id);


        recipeRepository.delete(recipe);
    }
}
