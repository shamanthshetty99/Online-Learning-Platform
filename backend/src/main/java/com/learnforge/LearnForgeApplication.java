package com.learnforge;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * LearnForge — Main entry point for Spring Boot application.
 *
 * Run with: mvn spring-boot:run
 * Or build jar: mvn clean package && java -jar target/learnforge-api-1.0.0.jar
 */
@SpringBootApplication
public class LearnForgeApplication {
    public static void main(String[] args) {
        SpringApplication.run(LearnForgeApplication.class, args);
    }
}
