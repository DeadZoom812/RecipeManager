package org.example.recipesmanager.security.user;

import org.example.recipesmanager.model.User;
import org.example.recipesmanager.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class SecurityUserDetailsService implements UserDetailsService {
    private UserRepository userRepository;

    public SecurityUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    protected User findUserByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElse(new User());
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        System.out.println("Ищем пользователя по username: " + username);

        if (username == null || username.isBlank()) {
            throw new UsernameNotFoundException("Username не может быть пустым");
        }
        return new SecurityUser(findUserByUsername(username));
    }
}
