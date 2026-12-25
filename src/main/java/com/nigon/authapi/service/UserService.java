package com.nigon.authapi.service;

import com.nigon.authapi.dto.LoginDto;
import com.nigon.authapi.dto.LoginResponseDto;
import com.nigon.authapi.dto.RegisterDto;
import com.nigon.authapi.model.User;
import com.nigon.authapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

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

    public LoginResponseDto login(LoginDto loginDto) {

        User user = userRepository.findByEmail(loginDto.getEmail())
                .orElseThrow(() -> new RuntimeException("Email ou senha incorretos"));

        if (!passwordEncoder.matches(loginDto.getPassword(), user.getPassword())) {
            throw new RuntimeException("Email ou senha incorretos");
        }

        String token = jwtService.generateToken(user);

        return new LoginResponseDto(token, user);

    }

    public User findById(Long id) {

        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

    }

}
