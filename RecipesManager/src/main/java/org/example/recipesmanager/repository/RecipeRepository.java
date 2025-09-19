package org.example.recipesmanager.repository;

import org.example.recipesmanager.model.Recipe;
import org.example.recipesmanager.model.RecipeStatus;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RecipeRepository extends JpaRepository<Recipe, Integer> {

    @EntityGraph(attributePaths = {"ingredients", "steps", "author"})
    Optional<Recipe> findWithDetailsById(Integer id);

    @EntityGraph(attributePaths = {"author"})
    List<Recipe> findByStatus(RecipeStatus status);

    @Query("SELECT r FROM Recipe r WHERE r.status = 'APPROVED'")
    List<Recipe> findAllApproved();

    @Query("SELECT r FROM Recipe r JOIN r.ingredients i WHERE r.status = 'APPROVED' AND LOWER(i.name) IN :ingredients " +
            "GROUP BY r HAVING COUNT(DISTINCT LOWER(i.name)) = :ingredientsCount")
    List<Recipe> findByAllIngredients(@Param("ingredients") List<String> ingredients,
                                      @Param("ingredientsCount") long count);

    @Query("SELECT DISTINCT r FROM Recipe r JOIN r.ingredients i WHERE r.status = 'APPROVED' AND LOWER(i.name) IN :ingredients")
    List<Recipe> findByAnyIngredients(@Param("ingredients") List<String> ingredients);

    @Query("SELECT DISTINCT r FROM Recipe r JOIN r.ingredients i WHERE " +
            "r.status = 'APPROVED' AND LOWER(i.name) LIKE LOWER(CONCAT('%', :ingredient, '%'))")
    List<Recipe> findByIngredientNameContaining(@Param("ingredient") String ingredient);

}
