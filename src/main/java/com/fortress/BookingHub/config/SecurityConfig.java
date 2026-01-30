package com.fortress.BookingHub.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity  // ovo omogućava @PreAuthorize u controller-ima
public class SecurityConfig {

    private final JwtAuthFilter jwtAuthFilter;

    public SecurityConfig(JwtAuthFilter jwtAuthFilter) {
        this.jwtAuthFilter = jwtAuthFilter;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // Isključi CSRF jer koristimo JWT i REST API
                .csrf(csrf -> csrf.disable())

                // Stateless session, jer JWT nosi autentifikaciju
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                // Definiši ko ima pristup kojim endpoint-ima
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/api/auth/**",
//                                "/api/channel-sync/**",
                                "/api/apartments/*/images",
                                "/api/apartments/{id}/images",
                                "/api/reservations/**",
                                "/api/calendar/**",
                                "/v3/api-docs/**",
                                "/swagger-ui/**",
                                "/swagger-ui.html"
                        ).permitAll() // javni endpoint-i i Swagger
                        .anyRequest().authenticated() // svi ostali zahtevaju autentifikaciju
                )

                // Dodaj naš JWT filter pre UsernamePasswordAuthenticationFilter
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
