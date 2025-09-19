package org.example.recipesmanager.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "comments")
public class Comments {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 1000)
    private String comment;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User author;

    @ManyToOne
    @JoinColumn(name = "recipe_id", nullable = false)
    private Recipe recipe;

    private Integer rating;

    @Column(name = "date", nullable = false)
    private LocalDateTime date = LocalDateTime.now();

    private double avg_rating;

    public Integer getId() {
        return id;
    }

    public String getComment() {
        return comment;
    }

    public User getAuthor() {
        return author;
    }

    public Recipe getRecipe() {
        return recipe;
    }

    public Integer getRating() {
        return rating;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public void setAuthor(User author) {
        this.author = author;
    }

    public void setRecipe(Recipe recipe) {
        this.recipe = recipe;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

}
