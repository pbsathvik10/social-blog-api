package com.example.socialblog.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Minimal security config: permits public access to auth endpoints and
 * requires authentication for message modification. Uses default basic auth user configured in application.properties.
 * NOTE: For production, implement full authentication (JWT, password hashing, etc.)
 */
@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf().disable() // disabled for demo
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/auth/**", "/api/messages", "/api/messages/*").permitAll()
                .anyRequest().authenticated()
            )
            .httpBasic();
        return http.build();
    }
}
