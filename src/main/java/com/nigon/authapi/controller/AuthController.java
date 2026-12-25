package com.nigon.authapi.controller;

import com.nigon.authapi.dto.LoginDto;
import com.nigon.authapi.dto.LoginResponseDto;
import com.nigon.authapi.dto.RegisterDto;
import com.nigon.authapi.dto.UserResponseDto;
import com.nigon.authapi.model.User;
import com.nigon.authapi.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;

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

}
