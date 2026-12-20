package com.nigon.authapi.service;

import com.nigon.authapi.model.User;
import com.nimbusds.jose.jwk.source.ImmutableSecret;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.time.Duration;
import java.time.Instant;
import java.util.Base64;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String SECRET_KEY;

    public SecretKey getSigningKey() {
        // Decodifica a chave Base64 armazenada na variável de ambiente JWT_SECRET (no intellij)
        byte[] keyBytes = Base64.getDecoder().decode(SECRET_KEY);

        if (keyBytes.length < 32) {
            throw new IllegalArgumentException("A chave precisa ter pelo menos 32 bytes");
        }

        // byte[] key, String algorithm ("HmacSHA256")
        return new SecretKeySpec(keyBytes, "HmacSHA256");
    }

    public String generateToken(User user) {

        Instant issuedAt = Instant.now();

        Instant expiresAt = issuedAt.plus(Duration.ofMinutes(20));

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .subject(String.valueOf(user.getId())) // adiciona o id do usuario como subject
                .issuedAt(issuedAt) // tempo de criação do token
                .expiresAt(expiresAt) // Define o momento em que o token expirará
                .build();

        NimbusJwtEncoder encoder = new NimbusJwtEncoder(
                new ImmutableSecret<>(getSigningKey())
        );

        JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();
        JwtEncoderParameters parameters = JwtEncoderParameters.from(header, claims);

        return encoder.encode(parameters).getTokenValue();
    }
}
