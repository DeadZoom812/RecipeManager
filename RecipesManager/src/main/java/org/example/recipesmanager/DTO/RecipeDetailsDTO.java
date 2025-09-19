package org.example.recipesmanager.DTO;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

public class RecipeDetailsDTO {
    private Integer id;
    private String title;
    private String description;
    private int cook_time;
    private String imageName;

    private List<IngredientDTO> ingredients;

    private List<StepsDTO> steps;

    private String authorUsername;

    public RecipeDetailsDTO() {
        this.id = id;
        this.title = title;
        this.description = description;
        this.cook_time = cook_time;
        this.imageName = imageName;
        this.ingredients = ingredients;
        this.steps = steps;
        this.authorUsername = authorUsername;
    }

    public Integer getId() {
        return id;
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

    public String getImageName() {
        return imageName;
    }

    public List<IngredientDTO> getIngredients() {
        return ingredients;
    }

    public List<StepsDTO> getSteps() {
        return steps;
    }

    public String getAuthorUsername() {
        return authorUsername;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public void setImageName(String imageName) {
        this.imageName = imageName;
    }

    public void setIngredients(List<IngredientDTO> ingredients) {
        this.ingredients = ingredients;
    }

    public void setSteps(List<StepsDTO> steps) {
        this.steps = steps;
    }

    public void setAuthorUsername(String authorUsername) {
        this.authorUsername = authorUsername;
    }
}
