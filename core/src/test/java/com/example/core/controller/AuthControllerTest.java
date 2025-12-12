//package com.example.core.controller;
//
//import com.example.auth.security.Roles;
//import com.example.auth.security.dto.LoginRequest;
//import com.example.auth.security.dto.RegisterRequest;
//import com.example.auth.security.entity.UserEntity;
//import com.example.auth.security.repository.UserRepository;
//import com.example.core.AbstractIntegrationBaseTest;
//import com.example.core.MindWellEntrypoint;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import jakarta.servlet.http.Cookie;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.http.MediaType;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.test.context.ActiveProfiles;
//import org.springframework.test.web.servlet.MockMvc;
//
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.cookie;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
//
//@SpringBootTest(
//        classes = MindWellEntrypoint.class,
//        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
//)
//@AutoConfigureMockMvc
//@ActiveProfiles("test")
//public class AuthControllerTest extends AbstractIntegrationBaseTest {
//
//    @Autowired
//    private MockMvc mockMvc;
//    @Autowired
//    private ObjectMapper objectMapper;
//
//    @Autowired
//    private PasswordEncoder passwordEncoder;
//
//    @Autowired
//    private UserRepository userRepository;
//
//    @BeforeEach
//    public void setUp() {
//        userRepository.deleteAll();
//    }
//
//    @Test
//    public void registerUser_ShouldReturnOk_WhenValidRegisterDto() throws Exception {
//        var registerRequest = new RegisterRequest(
//                "newuser",
//                "user@test.com",
//                "Password123"
//        );
//
//        mockMvc.perform(post("/api/auth/register")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(registerRequest)))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.user").value("user@test.com"))
//                .andExpect(jsonPath("$.role").value("USER"));
//    }
//
//    @Test
//    public void login_ShouldReturnAccessTokenAndUser_WhenCredentialsAreValid() throws Exception {
//        saveUser();
//
//        LoginRequest loginRequest = new LoginRequest(
//                "user@test.com",
//                "Password123"
//        );
//
//        mockMvc.perform(post("/api/auth/login")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(loginRequest)))
//                .andExpect(status().isOk())
//                .andExpect(header().exists("Authorization"))
//                .andExpect(cookie().exists("refresh_token"))
//                .andExpect(jsonPath("$.email").value("user@test.com"))
//                .andExpect(jsonPath("$.role").value("USER"));
//    }
//
//    @Test
//    public void logout_ShouldInvalidateAccessAndRefreshTokens() throws Exception {
//        saveUser();
//
//        LoginRequest loginRequest = new LoginRequest(
//                "user@test.com",
//                "Password123"
//        );
//
//        var loginResult = mockMvc.perform(post("/api/auth/login")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(loginRequest)))
//                .andExpect(status().isOk())
//                .andReturn();
//
//        String accessToken = loginResult.getResponse().getHeader("Authorization");
//        String refreshTokenCookie = loginResult.getResponse().getCookie("refresh_token").getValue();
//
//        mockMvc.perform(post("/api/auth/logout")
//                        .cookie(new Cookie("refresh_token", refreshTokenCookie))
//                        .header("Authorization", accessToken))
//                .andExpect(status().isOk())
//                .andExpect(content().string("Logged Out Successfully"))
//                .andExpect(cookie().maxAge("refresh_token", 0));
//    }
//
//    public UserEntity saveUser() {
//        var userEntity = UserEntity.builder()
//                .username("user")
//                .email("user@test.com")
//                .password(passwordEncoder.encode("Password123"))
//                .role(Roles.USER)
//                .build();
//        return userRepository.save(userEntity);
//    }
//}
//
