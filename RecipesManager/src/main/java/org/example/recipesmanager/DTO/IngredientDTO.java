package org.example.recipesmanager.DTO;

import org.example.recipesmanager.model.IngredientCategory;
import org.example.recipesmanager.model.UnitType;

public class IngredientDTO {
    private String name;
    private double weight;
    private String unit;
    private String category;

    public IngredientDTO() {
        this.name = name;
        this.weight = weight;
        this.unit = unit;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public double getWeight() {
        return weight;
    }

    public String getUnit() {
        return unit;
    }

    public String getCategory() {
        return category;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
