package com.example.Auth;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        // Загружаем .env
        Dotenv dotenv = Dotenv.configure()
                .ignoreIfMissing() // если файла нет, приложение не упадет
                .load();

        // Устанавливаем переменные в System properties, чтобы Spring мог их подхватить через @Value
        System.setProperty("JWT_SECRET_KEY", dotenv.get("JWT_SECRET_KEY", ""));
        System.setProperty("POSTGRES_PASSWORD", dotenv.get("POSTGRES_PASSWORD", ""));
        System.setProperty("GOOGLE_CLIENT_ID", dotenv.get("GOOGLE_CLIENT_ID", ""));
        System.setProperty("GOOGLE_CLIENT_SECRET", dotenv.get("GOOGLE_CLIENT_SECRET", ""));

        SpringApplication.run(Application.class, args);
    }
}
