package com.ilya.mitsoBlog.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**") // Разрешение для всех путей
                .allowedOrigins("http://localhost:3000") // Разрешенный источник
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // Разрешенные HTTP-методы
                .allowedHeaders("Content-Type", "Authorization") // Разрешенные заголовки
                .allowCredentials(true); // Разрешение на передачу куки, если используется
    }
}