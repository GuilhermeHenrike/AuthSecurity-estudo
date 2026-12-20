package com.nigon.authapi.controller;

import com.nigon.authapi.dto.LoginDto;
import com.nigon.authapi.dto.RegisterDto;
import com.nigon.authapi.dto.UserResponseDto;
import com.nigon.authapi.model.User;
import com.nigon.authapi.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
    public UserResponseDto login(@Valid @RequestBody LoginDto loginDto) {

        User user = userService.login(loginDto);

        return new UserResponseDto(user);
    }

}
