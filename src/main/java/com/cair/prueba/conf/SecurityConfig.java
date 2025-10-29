package com.cair.prueba.conf;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/v1/login").permitAll()
                .requestMatchers("/api/v1/usuarios/**").permitAll()
                .requestMatchers("/api/v1/prospectos/**").permitAll()
                .requestMatchers("/api/v1/roles/**").permitAll()
                .anyRequest().permitAll()
            )
            .httpBasic(basic -> basic.disable());

        return http.build();
    }
}
