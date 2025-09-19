package org.example.recipesmanager.DTO;

import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public class RecipeCreateDTO {
    private String title;
    private String description;
    private int cook_time;
    private MultipartFile image;
    private List<IngredientDTO> ingredients;
    private List<StepsDTO> steps;

    public RecipeCreateDTO(String title, String description, int cook_time, MultipartFile image,
                           List<IngredientDTO> ingredients, List<StepsDTO> steps) {
        this.title = title;
        this.description = description;
        this.cook_time = cook_time;
        this.image = image;
        this.ingredients = ingredients;
        this.steps = steps;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public int getCook_time() {
        return cook_time;
    }

    public MultipartFile getImage() {
        return image;
    }

    public List<IngredientDTO> getIngredients() {
        return ingredients;
    }

    public List<StepsDTO> getSteps() {
        return steps;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setCook_time(int cook_time) {
        this.cook_time = cook_time;
    }

    public void setImage(MultipartFile image) {
        this.image = image;
    }

    public void setIngredients(List<IngredientDTO> ingredients) {
        this.ingredients = ingredients;
    }

    public void setSteps(List<StepsDTO> steps) {
        this.steps = steps;
    }
}
