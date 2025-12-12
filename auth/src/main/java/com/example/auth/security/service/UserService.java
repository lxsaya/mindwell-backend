package com.example.auth.security.service;

import com.example.auth.security.Roles;
import com.example.auth.security.dto.LoginRequest;
import com.example.auth.security.dto.RegisterRequest;
import com.example.auth.security.entity.UserEntity;
import com.example.auth.security.exception.common.DefaultException;
import com.example.auth.security.exception.common.ErrorCode;
import com.example.auth.security.exception.UserAlreadyExistsException;
import com.example.auth.security.exception.UserNotFoundException;
import com.example.auth.security.repository.UserRepository;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {
    private final JwtService jwtService;
    private final RedisService redisService;
    private final UserDetailsService userDetailsService;
    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public Map<String, Object> authenticate(LoginRequest loginRequest, HttpServletResponse response) {
        try {
            UserEntity user = (UserEntity) userDetailsService.loadUserByUsername(loginRequest.email());
            if (user == null) {
                throw new UserNotFoundException(loginRequest.email());
            }

            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                    loginRequest.email(), loginRequest.password()));

            String accessToken = jwtService.generateAccessToken(user.getUsername());
            String refreshToken = jwtService.generateRefreshToken(user.getUsername());
            Cookie refreshTokenCookie = getRefreshTokenCookie(refreshToken);
            response.addCookie(refreshTokenCookie);
            return Map.of("access_token", accessToken, "user", user);
        } catch (Exception e) {
            log.error("Ошибка аутентификации: {}", e.getMessage(), e);
            throw new DefaultException("Ошибка аутентификации", ErrorCode.AUTHENTICATION_ERROR);
        }
    }

    public UserEntity register(RegisterRequest registerRequest) {
        try {
            if (userRepository.existsByEmail(registerRequest.email())) {
                throw new UserAlreadyExistsException("Пользователь с email " + registerRequest.email() + " уже существует");
            }

            if (userRepository.existsByUsername(registerRequest.username())) {
                throw new UserAlreadyExistsException("Имя пользователя " + registerRequest.username() + " уже занято");
            }

            log.info("Регистрация: username='{}', email='{}'", registerRequest.username(), registerRequest.email());

            UserEntity user = UserEntity.builder()
                    .username(registerRequest.username())
                    .email(registerRequest.email())
                    .password(passwordEncoder.encode(registerRequest.password()))
                    .role(Roles.USER)
                    .build();
            return userRepository.save(user);

        } catch (Exception e) {
            log.error("Ошибка при регистрации пользователя: {}", e.getMessage(), e);
            throw new DefaultException("Ошибка при регистрации пользователя", ErrorCode.REGISTRATION_ERROR);
        }
    }

    public void logout(HttpServletRequest request, HttpServletResponse response) {
        final String authHeader = request.getHeader("Authorization");
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String accessToken = authHeader.substring(7);
            invalidateToken(accessToken); // Добавляем access-токен в черный список
            log.info("Access token {} has been blacklisted.", accessToken);
        }

        if (request.getCookies() != null) {
            Arrays.stream(request.getCookies())
                    .filter(cookie -> "refresh_token".equals(cookie.getName()))
                    .findFirst()
                    .ifPresent(cookie -> {
                        String refreshToken = cookie.getValue();
                        invalidateToken(refreshToken);
                        invalidateRefreshTokenCookie(response, cookie);
                        log.info("Refresh token has been invalidated and cookie cleared.");
                    });
        } else {
            log.warn("Logout request received without any cookies.");
        }
    }

    public String refreshToken(HttpServletRequest request, HttpServletResponse response) {
        try {
            var refreshTokenCookie = Arrays.stream(request.getCookies())
                    .filter(cookie -> cookie.getName().equals("refresh_token"))
                    .findFirst()
                    .orElseThrow(() -> new DefaultException("Отсутствует refresh токен",
                            ErrorCode.REFRESH_TOKEN_IS_MISSING));
            var currentRefreshToken = refreshTokenCookie.getValue();

            if (redisService.hasToken(currentRefreshToken))
                return null;
            invalidateToken(currentRefreshToken);

            if (jwtService.validateToken(currentRefreshToken)) {
                var username = jwtService.extractSubject(currentRefreshToken);
                String accessToken = jwtService.generateAccessToken(username);
                String newRefreshToken = jwtService.generateRefreshToken(username);
                refreshTokenCookie = getRefreshTokenCookie(newRefreshToken);
                response.addCookie(refreshTokenCookie);
                return accessToken;
            } else {
                throw new DefaultException("Refresh token недействителен", ErrorCode.REFRESH_TOKEN_IS_INVALID);
            }
        } catch (Exception e) {
            log.error("Ошибка обновления токена: {}", e.getMessage(), e);
            throw new DefaultException("Ошибка обновления токена", ErrorCode.TOKEN_UPDATE_ERROR);
        }
    }

    private void invalidateToken(String token) {
        long expirationTimeInMilliseconds = jwtService.extractExpiration(token).getTime() - System.currentTimeMillis();
        log.info("Invalidating token with remaining : TTL: {} seconds", expirationTimeInMilliseconds);
        if(expirationTimeInMilliseconds > 0L){
            log.info("New Access Token Generated Successfully, Invalidating Previous Refresh token");
            redisService.setTokenWithTTL(token, "blacklisted", expirationTimeInMilliseconds, TimeUnit.MILLISECONDS);
        }
    }

    private Cookie getRefreshTokenCookie(String token) {
        var cookieMaxAge = (int) (jwtService.extractExpiration(token).getTime() - System.currentTimeMillis()) / 1000;
        if(cookieMaxAge < 0)
            cookieMaxAge = 0;
        Cookie refreshTokenCookie = new Cookie("refresh_token", (String) token);
        refreshTokenCookie.setHttpOnly(true);
        refreshTokenCookie.setSecure(true);
        refreshTokenCookie.setPath("/");
        refreshTokenCookie.setMaxAge(cookieMaxAge);
        return refreshTokenCookie;
    }

    private void invalidateRefreshTokenCookie(HttpServletResponse response, Cookie refreshTokenCookie) {
        refreshTokenCookie.setMaxAge(0);
        refreshTokenCookie.setPath("/");
        response.addCookie(refreshTokenCookie);
    }
}
