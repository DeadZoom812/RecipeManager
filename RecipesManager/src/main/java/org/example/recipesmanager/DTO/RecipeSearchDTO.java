package org.example.recipesmanager.DTO;

import jakarta.validation.constraints.NotNull;

import java.util.List;

public class RecipeSearchDTO {
    @NotNull(message = "Ingredients list cannot be null")
    private List<String> ingredients;

    private boolean strictSearch;

    private boolean partialMatch;

    public List<String> getIngredients() {
        return ingredients;
    }

    public void setIngredients(List<String> ingredients) {
        this.ingredients = ingredients;
    }

    public boolean isStrictSearch() {
        return strictSearch;
    }

    public boolean isPartialMatch() {
        return partialMatch;
    }

    public void setStrictSearch(boolean strictSearch) {
        this.strictSearch = strictSearch;
    }

    public void setPartialMatch(boolean partialMatch) {
        this.partialMatch = partialMatch;
    }
}
