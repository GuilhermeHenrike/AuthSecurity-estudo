package com.nigon.authapi.service;

import com.nigon.authapi.dto.LoginDto;
import com.nigon.authapi.dto.RegisterDto;
import com.nigon.authapi.model.User;
import com.nigon.authapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public User register(RegisterDto registerDto) {

        if (userRepository.existsByEmail(registerDto.getEmail())) {
            throw new RuntimeException("Este e-mail já está cadastrado!");
        }

        String passwordHash = passwordEncoder.encode(registerDto.getPassword());

        User user = new User();
        user.setEmail(registerDto.getEmail());
        user.setName(registerDto.getName());
        user.setPassword(passwordHash);

        return userRepository.save(user);
    }

    public User login(LoginDto loginDto) {

        User user = userRepository.findByEmail(loginDto.getEmail()).orElseThrow(() -> new RuntimeException("r"));

        if (!passwordEncoder.matches(loginDto.getPassword(), user.getPassword())) {
            throw new RuntimeException("Email ou senha incorretos");
        }

        return user;

    }

}
