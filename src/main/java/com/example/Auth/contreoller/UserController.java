package com.example.Auth.contreoller;

import com.example.Auth.dto.AppError;
import com.example.Auth.dto.ChangeRoleRequest;
import com.example.Auth.entity.Role;
import com.example.Auth.entity.User;
import com.example.Auth.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
@Tag(name = "Users", description = "Управление пользователями")
public class UserController {

    private final UserService userService;
    private final BCryptPasswordEncoder passwordEncoder;

    // --------------------- Создание пользователя ---------------------
    @Operation(summary = "Создать пользователя", description = "Создаёт нового пользователя. Пароль будет зашифрован.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Пользователь создан"),
            @ApiResponse(responseCode = "409", description = "Пользователь с таким username/email уже существует",
                    content = @Content(schema = @Schema(implementation = AppError.class))),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
                    content = @Content(schema = @Schema(implementation = AppError.class)))
    })
    @PostMapping
    public ResponseEntity<?> createUser(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Объект пользователя (username, email, password и т.д.)",
                    required = true,
                    content = @Content(schema = @Schema(implementation = User.class))
            )
            @org.springframework.web.bind.annotation.RequestBody User user) {

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userService.createNewUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body("Пользователь создан");
    }

    // --------------------- Изменение роли пользователя ---------------------
    @Operation(summary = "Изменить роль пользователя", description = "Изменяет роль (role в теле запроса)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Роль успешно изменена"),
            @ApiResponse(responseCode = "400", description = "Некорректное значение роли",
                    content = @Content(schema = @Schema(implementation = AppError.class))),
            @ApiResponse(responseCode = "404", description = "Пользователь не найден",
                    content = @Content(schema = @Schema(implementation = AppError.class))),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера",
                    content = @Content(schema = @Schema(implementation = AppError.class)))
    })
    @PatchMapping("/{username}/role")
    public ResponseEntity<?> changeUserRole(
            @PathVariable String username,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Тело запроса со строкой роли, например { \"role\": \"admin\" }",
                    required = true,
                    content = @Content(schema = @Schema(implementation = ChangeRoleRequest.class))
            )
            @org.springframework.web.bind.annotation.RequestBody ChangeRoleRequest request) {

        if (request.getRole() == null || request.getRole().isBlank()) {
            return ResponseEntity.badRequest().body("Поле 'role' не может быть пустым");
        }

        Role.RoleName roleName;
        try {
            roleName = Role.RoleName.valueOf(request.getRole().toUpperCase());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body("Некорректная роль: " + request.getRole());
        }

        userService.changeUserRole(username, roleName);
        return ResponseEntity.ok("Роль пользователя " + username + " изменена на " + roleName);
    }
}
