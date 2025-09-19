package org.example.recipesmanager.model;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "favorites")
public class Favorites {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToMany
    @JoinTable(
            name = "favorite_recipes",
            joinColumns = @JoinColumn(name = "favorites_id"),
            inverseJoinColumns = @JoinColumn(name = "recipes_id")
    )
    private Set<Recipe> recipe = new HashSet<>();

    public void addRecipe(Recipe recipe) {
        this.recipe.add(recipe);
    }

    public void removeRecipe(Recipe recipe) {
        this.recipe.remove(recipe);
    }

    public Integer getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public Set<Recipe> getRecipe() {
        return recipe;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setRecipe(Set<Recipe> recipe) {
        this.recipe = recipe;
    }
}
