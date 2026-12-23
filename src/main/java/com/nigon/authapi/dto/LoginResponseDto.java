package com.nigon.authapi.dto;

import com.nigon.authapi.model.User;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginResponseDto {

    private Long id;
    private String name;
    private String email;
    private String token;

    public LoginResponseDto(String token, User user) {
        this.token = token;
        this.id = user.getId();
        this.name = user.getName();
        this.email = user.getEmail();
    }

}
