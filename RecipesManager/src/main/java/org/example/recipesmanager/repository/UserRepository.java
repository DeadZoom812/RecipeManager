package org.example.recipesmanager.repository;

import org.example.recipesmanager.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);

    @Query("SELECT COUNT(r) FROM Recipe r WHERE r.author = :user AND r.status = 'APPROVED'")
    int countRecipesByAuthor(@Param("user") User user);


    @Query("SELECT AVG(c.rating) FROM Comments c WHERE c.recipe.author = :user")
    Double avgRatingByAuthor(@Param("user") User user);
}
