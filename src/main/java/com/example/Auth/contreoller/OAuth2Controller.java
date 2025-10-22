package com.example.Auth.contreoller;

import com.example.Auth.dto.AppError;
import com.example.Auth.dto.JwtResponse;
import com.example.Auth.entity.User;
import com.example.Auth.service.UserService;
import com.example.Auth.util.JwtTokenUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/oauth2")
@RequiredArgsConstructor
@Tag(name = "OAuth2", description = "OAuth2 логин (Google и т.д.)")
public class OAuth2Controller {

    private final UserService userService;
    private final JwtTokenUtils jwtTokenUtils;

    /**
     * Этот эндпоинт вызывается после успешной OAuth2 аутентификации.
     * Spring Security автоматически редиректит сюда через /login/oauth2/code/{provider}
     */
    @Operation(summary = "Успешная OAuth2-аутентификация",
            description = "После OAuth2 аутентификации возвращает JWT токен для пользователя.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "JWT токен успешно создан"),
            @ApiResponse(responseCode = "401", description = "OAuth2 аутентификация не пройдена")
    })
    @GetMapping("/success")
    public ResponseEntity<?> oauth2LoginSuccess(Authentication authentication) {

        OAuth2User oAuth2User = (OAuth2User) authentication.getPrincipal();
        Map<String, Object> attributes = oAuth2User.getAttributes();

        String email = (String) attributes.get("email");
        String name = (String) attributes.getOrDefault("name", email);

        // Если пользователя нет — создаём
        User user = userService.findByEmail(email)
                .orElseGet(() -> userService.registerOAuthUser(email, name));

        // Генерируем JWT
        String token = jwtTokenUtils.generateToken(userService.loadUserByUsername(user.getUsername()));

        return ResponseEntity.ok(new JwtResponse(token));
    }
}
