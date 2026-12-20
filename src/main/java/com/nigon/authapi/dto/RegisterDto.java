package com.nigon.authapi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterDto {

    @NotBlank(message = "É obrigatório digitar um nome")
    private String name;

    @NotBlank(message = "O e-mail é obrigatório")
    @Email(message = "Digite um e-mail válido")
    private String email;

    @NotBlank(message = "É obrigatório digitar uma senha")
    @Size(min = 8, message = "Digite uma senha de no mínimo 8 caracteres!")
    private String password;

}
