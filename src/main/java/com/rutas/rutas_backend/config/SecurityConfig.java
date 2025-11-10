package com.rutas.rutas_backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
  @Bean
  public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    http
        // 1. Deshabilitar CSFR: Crítico para Postman y API REST
        .csrf(AbstractHttpConfigurer::disable)

        // 2. Configuración de autorización
        // Requiere autenticación (Basic Auth) para todas las rutas API
        .authorizeHttpRequests(authorize -> authorize
            .requestMatchers("/api/**").authenticated()
            .anyRequest().authenticated())

        // 3. Usar autenticación básica
        .httpBasic(withDefaults());

    return http.build();
  }
}
