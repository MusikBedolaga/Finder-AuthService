package com.example.Auth.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@Schema(description = "DTO для регистрации пользователя")
public class RegistrationUserDto {
    @Schema(description = "Имя пользователя", example = "johndoe")
    private String username;

    @Schema(description = "Email пользователя", example = "john@example.com")
    private String email;

    @Schema(description = "Пароль", example = "P@ssw0rd")
    private String password;

    @Schema(description = "Время создания", example = "2025-10-22T12:34:56")
    private LocalDateTime createdAt = LocalDateTime.now();
}
