package org.example.recipesmanager.repository;

import org.example.recipesmanager.model.Steps;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StepsRepository extends JpaRepository<Steps, Integer> {
    List<Steps> findByRecipeId(Integer recipeId);

    @Modifying
    @Query("DELETE FROM Steps s WHERE s.recipe.id = :recipeId")
    void deleteByStepsId(@Param("recipeId") Integer recipeId);
}
