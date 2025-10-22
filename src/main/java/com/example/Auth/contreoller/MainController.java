package com.example.Auth.contreoller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

// Проверка
@RestController
@RequiredArgsConstructor
public class MainController {

    @GetMapping("/unsecured")
    public String unsecuredData() {
        return "unsecured";
    }

    @GetMapping("/secured")
    public String securedData() {
        return "secured";
    }

    @GetMapping("/admin")
    public String adminData() {
        return "admin";
    }

    @GetMapping("/info")
    public String userData(Principal principal) {
        return principal.getName();
    }
}
