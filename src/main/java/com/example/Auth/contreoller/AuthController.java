package com.example.Auth.contreoller;


import com.example.Auth.dto.AppError;
import com.example.Auth.dto.JwtRequest;
import com.example.Auth.dto.JwtResponse;
import com.example.Auth.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*; // ✅ правильный импорт здесь

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Tag(name = "Auth", description = "Аутентификация и получение JWT")
public class AuthController {

    private final AuthService authService;

    @Operation(
            summary = "Создать JWT токен",
            description = "Принимает логин и пароль (JwtRequest) и возвращает JWT токен (JwtResponse)."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Токен успешно создан",
                    content = @Content(schema = @Schema(implementation = JwtResponse.class))),
            @ApiResponse(responseCode = "401", description = "Неверный логин или пароль",
                    content = @Content(schema = @Schema(implementation = AppError.class)))
    })
    @PostMapping
    public ResponseEntity<?> createAuthToken(@RequestBody JwtRequest authRequest) {
        JwtResponse jwtResponse = authService.createAuthToken(authRequest);
        return ResponseEntity.ok(jwtResponse);
    }
}
