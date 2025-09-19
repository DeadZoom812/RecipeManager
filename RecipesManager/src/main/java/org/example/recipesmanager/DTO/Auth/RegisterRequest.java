package org.example.recipesmanager.DTO.Auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.Length;

public class RegisterRequest {

    @NotNull(message = "Имя должно быть указано")
    private String name;

    @NotNull(message = "Имя пользователя должно быть указано")
    private String username;

    @NotNull(message = "Пароль должен быть указан")
    @Length(message = "Длинна пароля должна быть от 5 символов", min = 5)
    private String password;

    @Email(message = "Введите корректную почту")
    private String email;

    public String getName() {
        return name;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getEmail() {
        return email;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
