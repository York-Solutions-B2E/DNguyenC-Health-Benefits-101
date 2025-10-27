package com.healthbenefits101.healthbenefitsbackend.config;

import org.springframework.context.annotation.Bean;

import org.springframework.context.annotation.Configuration;

import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import org.springframework.security.web.SecurityFilterChain;

import org.springframework.web.cors.CorsConfiguration;

import org.springframework.web.cors.CorsConfigurationSource;

import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration

@EnableWebSecurity

public class SecurityConfig {

    @Bean

    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http

                .csrf(csrf -> csrf.disable())

                .cors(cors -> {}) // enable CORS, uses the bean below

                .authorizeHttpRequests(auth -> auth

                        .requestMatchers("/", "/login/**", "/error").permitAll()

                        .anyRequest().authenticated()

                )

                .oauth2Login(oauth -> oauth

                        .defaultSuccessUrl("http://localhost:5173/dashboard", true)

                )

                .logout(logout -> logout

                        .logoutSuccessUrl("http://localhost:5173/login").permitAll()

                );

        return http.build();

    }

    @Bean

    public CorsConfigurationSource corsConfigurationSource() {

        CorsConfiguration c = new CorsConfiguration();

        c.setAllowedOrigins(List.of("http://localhost:5173"));

        c.setAllowedMethods(List.of("GET","POST","PUT","DELETE","OPTIONS"));

        c.setAllowedHeaders(List.of("*"));

        c.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();

        source.registerCorsConfiguration("/**", c);

        return source;

    }

}
 