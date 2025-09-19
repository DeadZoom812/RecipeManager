package org.example.recipesmanager.repository;

import org.example.recipesmanager.model.Ingredient;
import org.example.recipesmanager.model.IngredientCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IngredientRepository extends JpaRepository<Ingredient, Integer> {
    List<Ingredient> findByCategory(IngredientCategory category);

    List<Ingredient> findByRecipeId(Integer recipeId);

    @Modifying
    @Query("DELETE FROM Ingredient i WHERE i.recipe.id = :recipeId")
    void deleteByRecipeId(@Param("recipeId") Integer recipeId);
}
