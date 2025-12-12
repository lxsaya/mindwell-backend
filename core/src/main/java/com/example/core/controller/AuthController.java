package com.example.core.controller;


import com.example.auth.security.dto.LoginRequest;
import com.example.auth.security.dto.RegisterRequest;
import com.example.auth.security.entity.UserEntity;
import com.example.auth.security.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "Аутентификация", description = "API для регистрации, входа и выхода из системы")
public class AuthController {

    private final UserService userService;

    @Operation(summary = "Вход пользователя в систему")
    @PostMapping("/login")
    public ResponseEntity<?> authenticate(@RequestBody
                                              LoginRequest loginRequest, HttpServletResponse response) {
        var authenticationDetails = userService.authenticate(loginRequest, response);
        if(authenticationDetails != null && !authenticationDetails.isEmpty()){
            return ResponseEntity.ok()
                    .header("Authorization", "Bearer " + authenticationDetails.get("access_token"))
                    .body((UserEntity) authenticationDetails.get("user"));
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Username or Password");
    }

    @Operation(summary = "Refresh token")
    @PostMapping("/refresh")
    public ResponseEntity<?> refreshToken(HttpServletRequest request, HttpServletResponse response) {
        var accessToken = userService.refreshToken(request, response);
        if(accessToken != null)
            return ResponseEntity.ok()
                    .header("Authorization", "Bearer " + accessToken)
                    .build();
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Refresh Token");
    }

    @Operation(summary = "Регистрация пользователя")
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody @Valid RegisterRequest registerRequest) {
        var user = userService.register(registerRequest);
        return ResponseEntity.ok(user);
    }

    @Operation(summary = "Выход пользователя из системы")
    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpServletRequest request, HttpServletResponse response) {
        userService.logout(request, response);
        return ResponseEntity.ok("Logged Out Successfully");
    }
}