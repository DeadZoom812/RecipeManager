package org.example.recipesmanager.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;


@Entity
@Table(name = "ingredient")
public class Ingredient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String name;

    @Min(value = 0, message = "Значение веса не может быть меньше 0")
    private double weight;

    @Min(value = 0, message = "Значение каллорий не может быть меньше 0")
    private int calories;

    @Enumerated(EnumType.STRING)
    private UnitType unit;

    @Enumerated(EnumType.STRING)
    private IngredientCategory category;

    @ManyToOne
    @JoinColumn(name = "recipe_id")
    private Recipe recipe;


    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getWeight() {
        return weight;
    }

    public int getCalories() {
        return calories;
    }

    public UnitType getUnit() {
        return unit;
    }

    public IngredientCategory getCategory() {
        return category;
    }

    public Recipe getRecipe() {
        return recipe;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public void setCalories(int calories) {
        this.calories = calories;
    }

    public void setUnit(UnitType unit) {
        this.unit = unit;
    }

    public void setCategory(IngredientCategory category) {
        this.category = category;
    }

    public void setRecipe(Recipe recipe) {
        this.recipe = recipe;
    }
}
