package com.nigon.authapi.security;

import com.nigon.authapi.service.BlacklistService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.core.OAuth2Error;
import org.springframework.security.oauth2.core.OAuth2TokenValidator;
import org.springframework.security.oauth2.core.OAuth2TokenValidatorResult;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class JwtBlacklistValidator implements OAuth2TokenValidator<Jwt> {

    private final BlacklistService blacklistService;

    // a interface obriga a implementar o metodo validate
    @Override
    public OAuth2TokenValidatorResult validate(Jwt token) {

        // pega o id do token e passa para a variavel
        String jti = token.getId();

        // variavel criada para guardar o resultado se o token está revogado ou não
        boolean isRevoked;

        if (jti == null || jti.isBlank()) {
            return OAuth2TokenValidatorResult.failure(
                    new OAuth2Error("invalid_token", "token invalido", null)
            );
        }

        try {
            // usa a variavel pra ver se ela esta revogada
            isRevoked = blacklistService.isRevoked(jti);
        } catch (RuntimeException e) {
            return OAuth2TokenValidatorResult.failure(
                    new OAuth2Error("invalid_token", "falha ao verificar revogação do token", null)
            );
        }

            // se estiver revogada cria um failure e retorna o erro
        if (isRevoked) {
            return OAuth2TokenValidatorResult.failure(
                    new OAuth2Error("invalid_token", "token revogado", null)
            );
        }

        // Se não estiver revogado, aprova a validação
        return OAuth2TokenValidatorResult.success();
    }

}
