package com.example.auth.security.config;

import com.example.auth.security.Roles;
import com.example.auth.security.entity.UserEntity;
import com.example.auth.security.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {

        createUserIfNotFound("admin", "admin@example.com", "admin123", Roles.ADMIN);

        createUserIfNotFound("user", "user@example.com", "user123", Roles.USER);
    }

    private void createUserIfNotFound(String username, String email, String password, Roles role) {
        if (userRepository.findByEmail(email).isEmpty()) {
            UserEntity user = UserEntity.builder()
                    .username(username)
                    .email(email)
                    .password(passwordEncoder.encode(password))
                    .role(role)
                    .build();

            userRepository.save(user);
            System.out.println("Создан пользователь: " + email + " с ролью " + role);
        } else {
            System.out.println("Пользователь уже существует: " + email);
        }
    }
}