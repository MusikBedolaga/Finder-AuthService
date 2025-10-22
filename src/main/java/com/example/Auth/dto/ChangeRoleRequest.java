package com.example.Auth.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Schema(description = "Изменение роли")
public class ChangeRoleRequest {

    @Schema(description = "Роль (например: ADMIN или USER)", example = "admin")
    private String role;
}
