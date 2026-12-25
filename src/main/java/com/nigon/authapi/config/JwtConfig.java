package com.nigon.authapi.config;

import com.nigon.authapi.service.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;

@Configuration
@RequiredArgsConstructor
public class JwtConfig {

    private final JwtService jwtService;

    // O JwtConfig configura o mecanismo que verifica
    // a autenticidade das assinaturas dos JWTs.
    @Bean
    public NimbusJwtDecoder jwtDecoder() {
        // passa pro decoder a secretKey que é retornada pelo método getSigningKey do JwtService
        return NimbusJwtDecoder.withSecretKey(jwtService.getSigningKey())
                .macAlgorithm(MacAlgorithm.HS256) // define o algoritmo que vai ser utilizado
                .build(); // Finaliza a configuração e constrói o objeto NimbusJwtDecoder
    }

}