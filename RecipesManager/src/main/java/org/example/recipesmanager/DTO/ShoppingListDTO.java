package org.example.recipesmanager.DTO;

import org.example.recipesmanager.model.IngredientCategory;
import org.example.recipesmanager.model.UnitType;

public class ShoppingListDTO {
    private String name;
    private double weight;
    private UnitType unit;
    private IngredientCategory category;

    public String getName() {
        return name;
    }

    public double getWeight() {
        return weight;
    }

    public UnitType getUnit() {
        return unit;
    }

    public IngredientCategory getCategory() {
        return category;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public void setUnit(UnitType unit) {
        this.unit = unit;
    }

    public void setCategory(IngredientCategory category) {
        this.category = category;
    }

}
