package com.ecogest.ecogestresiduos.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable()) // desactiva CSRF para poder probar con Postman
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/**").permitAll()  // permite todo lo de /api
                        .anyRequest().permitAll()                 // permite todo lo demás
                )
                .httpBasic(Customizer.withDefaults()) // no lo usaremos luego, pero está ok para desarrollo
                .formLogin(form -> form.disable());   // desactiva formulario de login por defecto

        return http.build();
    }
}
