package com.Api_rest.API_rest.Security;

import com.Api_rest.API_rest.User.User;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class JWTUtils {
    @Value("${jwt.secret}")
    private String SECRET;
    private final long EXPIRACION = 86400000; // 1 día en ms

    public String generarToken(User user) {
        List<String> roles = user.getRoles().stream()
                .map(role -> role.getName().name()) // ROLE_ADMIN, ROLE_USER, etc.
                .collect(Collectors.toList());

        return JWT.create()
                .withSubject(user.getUsername())
                .withClaim("roles", roles)
                .withIssuedAt(new Date())
                .withExpiresAt(new Date(System.currentTimeMillis() + EXPIRACION))
                .sign(Algorithm.HMAC256(SECRET));
    }
}
