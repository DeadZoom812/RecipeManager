package org.example.recipesmanager.DTO;

public class UserDTO {
    private Integer id;
    private String username;
    private String email;
    private int recipe_count;
    private double avg_rating;

    public UserDTO(Integer id, String username, String email, int recipe_count, double avg_rating) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.recipe_count = recipe_count;
        this.avg_rating = avg_rating;
    }

    public UserDTO() {

    }

    public Integer getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public int getRecipe_count() {
        return recipe_count;
    }

    public double getAvg_rating() {
        return avg_rating;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setRecipe_count(int recipe_count) {
        this.recipe_count = recipe_count;
    }

    public void setAvg_rating(double avg_rating) {
        this.avg_rating = avg_rating;
    }
}
