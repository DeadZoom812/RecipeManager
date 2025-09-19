package org.example.recipesmanager.controller;

import org.example.recipesmanager.DTO.UserDTO;
import org.example.recipesmanager.model.User;
import org.example.recipesmanager.repository.UserRepository;
import org.example.recipesmanager.security.user.SecurityUser;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/profile")
    public ResponseEntity<UserDTO> getUserProfile(
            @AuthenticationPrincipal SecurityUser securityUser) {
        User user = securityUser.getUser();

        UserDTO profile = new UserDTO();
        profile.setUsername(user.getUsername());
        profile.setEmail(user.getEmail());
        profile.setRecipe_count(userRepository.countRecipesByAuthor(user));
        profile.setAvg_rating(userRepository.avgRatingByAuthor(user));

        return ResponseEntity.ok(profile);
    }
}
