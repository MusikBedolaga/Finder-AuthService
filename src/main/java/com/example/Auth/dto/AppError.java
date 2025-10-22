package com.example.Auth.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

@Data
@Schema(description = "Ошибка API")
public class AppError {

    @Schema(description = "HTTP код ошибки", example = "401")
    private int status;

    @Schema(description = "Текст ошибки", example = "Неверный логин или пароль")
    private String message;

    @Schema(description = "Дата ошибки", example = "10.10.2025")
    private Date timestamp;

    public AppError(int status, String message) {
        this.status = status;
        this.message = message;
        this.timestamp = new Date();
    }
}
