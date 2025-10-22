package com.example.Auth.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Запрос на аутентификацию (логин/пароль)")
public class JwtRequest {

    @Schema(description = "Имя пользователя", example = "Adam", required = true)
    private String username;

    @Schema(description = "Пароль (минимум 2 символа)", example = "user123", required = true)
    private String password;
}
