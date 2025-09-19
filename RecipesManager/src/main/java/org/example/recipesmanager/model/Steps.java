package org.example.recipesmanager.model;

import jakarta.persistence.*;


@Entity

public class Steps {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private int step_number;

    @Column(length = 500)
    private String step;

    @ManyToOne
    @JoinColumn(name = "recipe_id")
    private Recipe recipe;

    public Integer getId() {
        return id;
    }

    public int getStep_number() {
        return step_number;
    }

    public String getStep() {
        return step;
    }

    public Recipe getRecipe() {
        return recipe;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setStep_number(int step_number) {
        this.step_number = step_number;
    }

    public void setStep(String step) {
        this.step = step;
    }

    public void setRecipe(Recipe recipe) {
        this.recipe = recipe;
    }
}
