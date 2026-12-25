package com.nigon.authapi.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {

        // Desabilita a proteção contra ataques CSRF.
        // Adequado para nossa API stateless com autenticação via JWT.
        httpSecurity.csrf(auth -> {
            auth.disable();
        });

        // Não mantém sessões HTTP
        httpSecurity.sessionManagement(config -> {
            config.sessionCreationPolicy(SessionCreationPolicy.STATELESS);
        });

        httpSecurity.authorizeHttpRequests(auth -> {
            // endpoints, permita todos, outras requisições devem ser com usuarios autenticados
            auth.requestMatchers("/auth/login", "/auth/register").permitAll().anyRequest().authenticated();
        });

        // configura o Spring Security para funcionar como um Resource Server,
        // capaz de proteger recursos usando tokens de acesso.
        httpSecurity.oauth2ResourceServer(auth -> {
            // configura a autenticação utilizando JWT utilizando as configurações padrões do Spring.
            auth.jwt(Customizer.withDefaults());
        });

        // passa pelos filtros que aplicamos e intercepta se preciso antes de chegar ao controller
        return httpSecurity.build();
    }

}
