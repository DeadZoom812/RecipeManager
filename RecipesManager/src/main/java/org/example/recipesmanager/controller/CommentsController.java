package org.example.recipesmanager.controller;

import org.example.recipesmanager.DTO.CommentsDTO;
import org.example.recipesmanager.model.Comments;
import org.example.recipesmanager.service.CommentService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comments")
public class CommentsController {
    private final CommentService commentService;

    public CommentsController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping
    public ResponseEntity<CommentsDTO> addComment(
            @RequestBody CommentsDTO commentDTO,
            Authentication authentication) {
        CommentsDTO comment = commentService.addComment(commentDTO, authentication);
        return ResponseEntity.ok(comment);
    }

    @GetMapping("/recipes/{id}")
    public ResponseEntity<List<CommentsDTO>> getRecipeComments(
            @PathVariable Integer id) {
        List<CommentsDTO> comments = commentService.getRecipeComments(id);
        return ResponseEntity.ok(comments);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteComment(
            @PathVariable Integer id,
            Authentication authentication
    ) {
        commentService.deleteComment(id, authentication);
        return ResponseEntity.noContent().build();
    }
}
