package com.nigon.authapi.controller;

import com.nigon.authapi.dto.LoginDto;
import com.nigon.authapi.dto.LoginResponseDto;
import com.nigon.authapi.dto.RegisterDto;
import com.nigon.authapi.dto.UserResponseDto;
import com.nigon.authapi.model.User;
import com.nigon.authapi.service.BlacklistService;
import com.nigon.authapi.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.time.Duration;
import java.time.Instant;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;
    private final BlacklistService blacklistService;

    @PostMapping("/register")
    public UserResponseDto register(@Valid @RequestBody RegisterDto registerDto) {

        User user = userService.register(registerDto);

        return new UserResponseDto(user);
    }


    @PostMapping("/login")
    public LoginResponseDto login(@Valid @RequestBody LoginDto loginDto) {

        return userService.login(loginDto);
    }

    @GetMapping("/teste")
    public String teste() {
        return "JWT funcionando!";
    }

    @GetMapping("/me")
    public UserResponseDto me(@AuthenticationPrincipal Jwt jwt) {

        Long idUser = Long.parseLong(jwt.getSubject());

        User user = userService.findById(idUser);

        return new UserResponseDto(user);
    }

    @PostMapping("/logout")
    public void logout(@AuthenticationPrincipal Jwt jwt) {

        String jti = jwt.getId();
        Instant expires = jwt.getExpiresAt();

        // pega o momento atual
        Instant now = Instant.now();

        // compara o momento atual com o momento em que expira
        Duration remainingTime = Duration.between(now, expires);

        // Se não for negativo ou zero ele pode revogar tokens
        if (!remainingTime.isNegative() || !remainingTime.isZero()) {
            blacklistService.revokeToken(jti, remainingTime);
        }

    }

}
