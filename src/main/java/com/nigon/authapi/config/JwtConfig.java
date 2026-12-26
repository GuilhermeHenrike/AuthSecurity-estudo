package com.nigon.authapi.config;

import com.nigon.authapi.security.JwtBlacklistValidator;
import com.nigon.authapi.service.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.core.DelegatingOAuth2TokenValidator;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwtValidators;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;

@Configuration
@RequiredArgsConstructor
public class JwtConfig {

    private final JwtService jwtService;
    private final JwtBlacklistValidator jwtBlacklistValidator;

    // O JwtConfig configura o mecanismo que verifica
    // a autenticidade das assinaturas dos JWTs.
    @Bean
    public NimbusJwtDecoder jwtDecoder() {

        // coloca o objeto dentro da variavel decoder
        NimbusJwtDecoder decoder = NimbusJwtDecoder
                // passa pro decoder a secretKey que é retornada pelo método getSigningKey do JwtService
                .withSecretKey(jwtService.getSigningKey())
                .macAlgorithm(MacAlgorithm.HS256) // define o algoritmo que vai ser utilizado
                .build(); // Finaliza a configuração e constrói o objeto NimbusJwtDecoder

        // o JwtValidator pertence ao objeto NimbusJwtDecoder já construido (build())
        // usa a variavel decoder para definir como o objeto vai ser validado
        decoder.setJwtValidator(
                // ele executa os validadores e reúne os resultados das validações
                // success (ok), failure (falha)
                new DelegatingOAuth2TokenValidator<>(
                        JwtValidators.createDefault(), // usa a validação padrão
                        // utiliza o metodo validate implementado obrigatoriamente pela interface
                        jwtBlacklistValidator
                )
        );

        return decoder;
    }

}