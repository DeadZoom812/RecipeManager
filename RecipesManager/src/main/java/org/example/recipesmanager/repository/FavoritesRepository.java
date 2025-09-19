package org.example.recipesmanager.repository;

import org.example.recipesmanager.model.Favorites;
import org.example.recipesmanager.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface FavoritesRepository extends JpaRepository<Favorites, Integer> {
    Favorites findByUser(User user);

    @Modifying
    @Query("DELETE FROM Favorites f WHERE f.user.id = :userId AND EXISTS " +
            "(SELECT r FROM Recipe r WHERE r.id = :recipeId AND r MEMBER OF f.recipe)")
    void removeFromFavorites(@Param("userId") Integer userId, @Param("recipeId") Integer recipeId);

    @Query("SELECT CASE WHEN COUNT(f) > 0 THEN true ELSE false END " +
            "FROM Favorites f JOIN f.recipe r " +
            "WHERE f.user.id = :userId AND r.id = :recipeId")
    boolean isRecipeInFavorites(@Param("userId") Integer userId, @Param("recipeId") Integer recipeId);
}
