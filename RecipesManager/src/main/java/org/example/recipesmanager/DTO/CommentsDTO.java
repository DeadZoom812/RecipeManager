package org.example.recipesmanager.DTO;

import jakarta.validation.constraints.NotNull;

public class CommentsDTO {

    private Integer id;

    public Integer recipeId;

    @NotNull(message = "Комментарий не должен быть пустым")
    public String comment;

    public int rating;

    private String formattedDate;

    private String authorUsername;

    public Integer getRecipeId() {
        return recipeId;
    }

    public String getComment() {
        return comment;
    }

    public int getRating() {
        return rating;
    }

    public Integer getId() {
        return id;
    }

    public String getAuthorUsername() {
        return authorUsername;
    }

    public String getFormattedDate() {
        return formattedDate;
    }

    public void setRecipeId(Integer recipeId) {
        this.recipeId = recipeId;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public void setFormattedDate(String formattedDate) {
        this.formattedDate = formattedDate;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setAuthorUsername(String authorUsername) {
        this.authorUsername = authorUsername;
    }
}
