package com.example.chat.sessions.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import java.util.Arrays;

@Configuration
public class CorsConfig {
    @Bean
    public CorsFilter corsFilter(@Value("${chat.cors.allowed-origins:*}") String origins) {
        CorsConfiguration config = new CorsConfiguration();
        if ("*".equals(origins)) {
            config.addAllowedOriginPattern("*");
        } else {
            Arrays.stream(origins.split(",")).forEach(s -> config.addAllowedOrigin(s.trim()));
        }
        config.addAllowedHeader("*");
        config.addAllowedMethod("*");
        config.setAllowCredentials(true);
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return new CorsFilter(source);
    }
}
