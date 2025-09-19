package org.example.recipesmanager.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.example.recipesmanager.DTO.Auth.AuthRequest;
import org.example.recipesmanager.DTO.Auth.AuthResponse;
import org.example.recipesmanager.DTO.Auth.RegisterRequest;
import org.example.recipesmanager.DTO.Response.ResponseMessage;
import org.example.recipesmanager.model.User;
import org.example.recipesmanager.repository.UserRepository;
import org.example.recipesmanager.security.jwt.JwtBlacklist;
import org.example.recipesmanager.security.jwt.JwtUtils;
import org.example.recipesmanager.security.user.SecurityUser;
import org.example.recipesmanager.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthenticationController {
    private static final Logger logger = LoggerFactory.getLogger(AuthenticationController.class);

    private UserService userService;
    private final UserRepository userRepository;
    private AuthenticationManager authenticationManager;
    private JwtUtils jwtUtils;
    private JwtBlacklist jwtBlacklist;

    @Autowired
    public AuthenticationController(UserService userService, UserRepository userRepository,
                                    AuthenticationManager authenticationManager, JwtUtils jwtUtils,
                                    JwtBlacklist jwtBlacklist) {
        this.userService = userService;
        this.userRepository = userRepository;
        this.authenticationManager = authenticationManager;
        this.jwtUtils = jwtUtils;
        this.jwtBlacklist = jwtBlacklist;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody AuthRequest request) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getUsername(),
                            request.getPassword()
                    )
            );
            System.out.println("Попытка входа для: " + request.getUsername());

            SecurityUser userDetails = (SecurityUser) authentication.getPrincipal();
            String jwt = jwtUtils.generateToken(userDetails);

            logger.info("Сгенерирован токен для пользователя: {}", request.getUsername());
            logger.debug("Токен: {}", jwt);

            return new ResponseEntity<>(new AuthResponse("Вы успешно вошли в систему", jwt), HttpStatus.OK);
        } catch (BadCredentialsException e) {
            return new ResponseEntity<>(new AuthResponse("Неверные учетные данные"), HttpStatus.UNAUTHORIZED);
        }
    }

    @PostMapping("/logout")
    public ResponseMessage logout(HttpServletRequest request) {
        String header = request.getHeader("Authorization");
        if (header != null && header.startsWith("Bearer ")) {
            String token = header.substring(7);
            jwtBlacklist.blacklist(token);
        }
        return new ResponseMessage("Вы вышли из системы");
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request) {
        try {
            userService.registerUser(request);
            return ResponseEntity.ok(new AuthResponse("Регистрация успешна"));
        } catch (ResponseStatusException e) {
            return ResponseEntity.status(e.getStatusCode())
                    .body(new AuthResponse(e.getReason()));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new AuthResponse("Произошла ошибка при регистрации"));
        }
    }

    @GetMapping("/current-user")
    public User currentUser(@AuthenticationPrincipal SecurityUser securityUser) {
        return securityUser.getUser();
    }

}