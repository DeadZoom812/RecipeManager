package org.example.recipesmanager.repository;

import org.example.recipesmanager.model.Comments;
import org.example.recipesmanager.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentsRepository extends JpaRepository<Comments, Integer> {
    List<Comments> findByRecipeIdOrderByDateDesc(Integer recipeId);
    int countByAuthor(User author);

    @Query("SELECT AVG(c.rating) FROM Comments c WHERE c.author = :user")
    Double avgRatingByAuthor(@Param("user") User user);

    @Modifying
    @Query("DELETE FROM Comments c WHERE c.recipe.id = :recipeId")
    void deleteByCommentId(@Param("recipeId") Integer recipeId);

}
