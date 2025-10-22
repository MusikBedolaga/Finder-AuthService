package com.example.Auth;

import com.example.Auth.dto.AppError;
import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    // 404 — Пользователь не найден
    @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<AppError> handleUserNotFound(UsernameNotFoundException ex) {
        logger.warn("User not found: {}", ex.getMessage());
        AppError error = new AppError(
                HttpStatus.NOT_FOUND.value(),
                "User not found: " + ex.getMessage()
        );
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    // 400 — Плохой запрос
    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<AppError> handleBadRequest(BadRequestException ex) {
        logger.warn("Bad request: {}", ex.getMessage());
        AppError error = new AppError(
                HttpStatus.BAD_REQUEST.value(),
                "Bad request: " + ex.getMessage()
        );
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    // 401 — Неверные креденшлы (например, неправильный логин/пароль)
    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<AppError> handleUnauthorized(BadCredentialsException ex) {
        logger.warn("Unauthorized: {}", ex.getMessage());
        AppError error = new AppError(
                HttpStatus.UNAUTHORIZED.value(),
                "Unauthorized: " + ex.getMessage()
        );
        return new ResponseEntity<>(error, HttpStatus.UNAUTHORIZED);
    }

    // 403 — Нет доступа
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<AppError> handleForbidden(AccessDeniedException ex) {
        logger.warn("Access denied: {}", ex.getMessage());
        AppError error = new AppError(
                HttpStatus.FORBIDDEN.value(),
                "Forbidden: " + ex.getMessage()
        );
        return new ResponseEntity<>(error, HttpStatus.FORBIDDEN);
    }

    // 500 — Все остальные ошибки
    @ExceptionHandler(Exception.class)
    public ResponseEntity<AppError> handleAllExceptions(Exception ex) {
        logger.error("Internal server error", ex);
        AppError error = new AppError(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Internal Server Error: " + ex.getMessage()
        );
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
