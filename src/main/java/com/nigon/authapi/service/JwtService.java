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
import java.util.UUID;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String SECRET_KEY;

    // Obtém a chave secreta e decodifica seu conteúdo Base64 para bytes.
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

        // preenchendo informações do JWT (token)
        Instant issuedAt = Instant.now();
        Instant expiresAt = issuedAt.plus(Duration.ofMinutes(20));

        // Define as claims (informações) que serão armazenadas no payload do JWT.
        JwtClaimsSet claims = JwtClaimsSet.builder()
                .subject(String.valueOf(user.getId())) // adiciona o id do usuario como subject
                .issuedAt(issuedAt) // tempo de criação do token
                .expiresAt(expiresAt) // Define o momento em que o token expirará
                .id(UUID.randomUUID().toString()) // jti: gera um identificador único para cada token emitido.
                .build();

        // Cria o encoder responsável por gerar e assinar o JWT.
        NimbusJwtEncoder encoder = new NimbusJwtEncoder(
                new ImmutableSecret<>(getSigningKey())
        );

        // Define o algoritmo de assinatura do JWT e constrói seu cabeçalho
        // Define HS256, que corresponde ao HmacSHA256 utilizado pela chave secreta.
        JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();

        // Reúne o cabeçalho e as claims para o encoder.
        JwtEncoderParameters parameters = JwtEncoderParameters.from(header, claims);

        // gera o token
        return encoder.encode(parameters).getTokenValue();
    }
}
