package org.example.recipesmanager.service;

import jakarta.transaction.Transactional;
import org.example.recipesmanager.DTO.CommentsDTO;
import org.example.recipesmanager.model.Comments;
import org.example.recipesmanager.model.Recipe;
import org.example.recipesmanager.model.User;
import org.example.recipesmanager.model.UserRole;
import org.example.recipesmanager.repository.CommentsRepository;
import org.example.recipesmanager.repository.RecipeRepository;
import org.example.recipesmanager.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CommentService {

    private final CommentsRepository commentsRepository;
    private final UserRepository userRepository;
    private final RecipeRepository recipeRepository;

    public CommentService(CommentsRepository commentsRepository, UserRepository userRepository, RecipeRepository recipeRepository) {
        this.commentsRepository = commentsRepository;
        this.userRepository = userRepository;
        this.recipeRepository = recipeRepository;
    }

    public CommentsDTO addComment(CommentsDTO commentDTO, Authentication authentication) {
        User author = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Recipe recipe = recipeRepository.findById(commentDTO.getRecipeId())
                .orElseThrow(() -> new RuntimeException("Recipe not found"));

        Comments comment = new Comments();
        comment.setComment(commentDTO.getComment());
        comment.setRating(commentDTO.getRating());
        comment.setAuthor(author);
        comment.setRecipe(recipe);
        comment.setDate(LocalDateTime.now());

        Comments savedComment = commentsRepository.save(comment);

        return convertsToDTO(savedComment);
    }

    public List<CommentsDTO> getRecipeComments(Integer recipeId) {
        return commentsRepository.findByRecipeIdOrderByDateDesc(recipeId)
                .stream()
                .map(this::convertsToDTO)
                .collect(Collectors.toList());
    }

    public Double getAverageRatingByAuthor(User user) {
        return commentsRepository.avgRatingByAuthor(user);
    }

    private String formatDate(LocalDateTime date) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
        return date.format(formatter);
    }

    private CommentsDTO convertsToDTO(Comments comment) {
        CommentsDTO dto = new CommentsDTO();
        dto.setId(comment.getId());
        dto.setComment(comment.getComment());
        dto.setAuthorUsername(comment.getAuthor().getUsername());
        dto.setRating(comment.getRating());
        dto.setFormattedDate(formatDate(comment.getDate()));
        dto.setRecipeId(comment.getRecipe().getId());

        return dto;
    }

    @Transactional
    public void deleteComment(Integer commentId, Authentication authentication) {
        Comments comment = commentsRepository.findById(commentId)
                .orElseThrow(() -> new RuntimeException("Comment not found"));

        User currentUser = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (currentUser.getRole() != UserRole.ADMIN &&
                !comment.getAuthor().getId().equals(currentUser.getId())) {
            throw new RuntimeException("You don't have permission to delete this comment");
        }

        commentsRepository.delete(comment);
    }

}
