package com.example.auth.security.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.util.StreamUtils;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.util.Date;

@Service
public class JwtService {

    private static final long ACCESS_TOKEN_TTL = 60 * 60 * 1000;              // 5 минут
    private static final long REFRESH_TOKEN_TTL = 7 * 24 * 3600 * 1000;      // 7 дней
    @Value("classpath:keys/private.pem")
    private Resource rsaPrivateKeyResource;
    @Value("classpath:keys/public.pem")
    private Resource rsaPublicKeyResource;

    public PrivateKey generatePrivateKey() {
        try (InputStream in = rsaPrivateKeyResource.getInputStream()) {
            byte[] keyBytes = StreamUtils.copyToByteArray(in);
            String pem = new String(keyBytes, StandardCharsets.UTF_8)
                    // Удаляем PEM‑заголовки/футеры
                    .replaceAll("-----BEGIN PRIVATE KEY-----", "")
                    .replaceAll("-----END PRIVATE KEY-----", "")
                    .replaceAll("\\s+", "");
            byte[] decoded = Base64.getDecoder().decode(pem);
            PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(decoded);
            return KeyFactory.getInstance("RSA").generatePrivate(keySpec);
        } catch (Exception e) {
            throw new RuntimeException("Не удалось загрузить приватный ключ", e);
        }
    }

    public PublicKey generatePublicKey() {
        try (InputStream in = rsaPublicKeyResource.getInputStream()) {
            byte[] keyBytes = StreamUtils.copyToByteArray(in);
            String pem = new String(keyBytes, StandardCharsets.UTF_8)
                    .replaceAll("-----BEGIN PUBLIC KEY-----", "")
                    .replaceAll("-----END PUBLIC KEY-----", "")
                    .replaceAll("\\s+", "");
            byte[] decoded = Base64.getDecoder().decode(pem);
            X509EncodedKeySpec keySpec = new X509EncodedKeySpec(decoded);
            return KeyFactory.getInstance("RSA").generatePublic(keySpec);
        } catch (Exception e) {
            throw new RuntimeException("Не удалось загрузить публичный ключ", e);
        }
    }

    public String generateAccessToken(String username) {
        long expirationDate = System.currentTimeMillis() + ACCESS_TOKEN_TTL;
        return Jwts.builder()
                .header().type("JWT").and()
                .subject(username)
                .claim("type", "access_token")
                .issuedAt(currentDate())
                .expiration(new Date(expirationDate))
                .signWith(generatePrivateKey()).compact();
    }

    public String generateRefreshToken(String username) {
        long expirationDate = System.currentTimeMillis() + REFRESH_TOKEN_TTL;
        return Jwts.builder()
                .header().type("JWT").and()
                .subject(username)
                .claim("type", "refresh_token")
                .issuedAt(currentDate())
                .expiration(new Date(expirationDate))
                .signWith(generatePrivateKey()).compact();
    }

    public Claims extractClaims(String token) {
        try {
            return Jwts.parser()
                    .verifyWith(generatePublicKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Date extractExpiration(String token) {
        return extractClaims(token).getExpiration();
    }

    public String extractSubject(String token) {
        return extractClaims(token).getSubject();
    }

    public String extractTokenType(String token) {
        return (String) extractClaims(token).get("type");
    }

    public boolean validateToken(String jwtToken) {
        return extractExpiration(jwtToken).after(new Date());
    }
    public boolean validateToken(String jwtToken, UserDetails userDetails) {
        final String username = extractSubject(jwtToken);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(jwtToken));
    }

    public boolean isTokenValid(String jwtToken) {
        return !isTokenExpired(jwtToken);
    }

    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    private Date currentDate() {
        return new Date();
    }
}
