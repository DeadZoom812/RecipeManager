package org.example.recipesmanager.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "shopping_lists")
public class ShoppingList {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String name;

    private double weight;

    @Enumerated(EnumType.STRING)
    private UnitType unit;

    @Enumerated(EnumType.STRING)
    private IngredientCategory category;

    private boolean purchased = false;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public Integer getId() {
        return id;
    }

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


    public boolean isPurchased() {
        return purchased;
    }

    public User getUser() {
        return user;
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

    public void setUnit(UnitType unit) {
        this.unit = unit;
    }

    public void setCategory(IngredientCategory category) {
        this.category = category;
    }

    public void setPurchased(boolean purchased) {
        this.purchased = purchased;
    }

    public void setUser(User user) {
        this.user = user;
    }

    }
