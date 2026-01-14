package com.pearl.hrms.configuration;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pearl.hrms.exception.CustomerErrorResponse;
import com.pearl.hrms.jwtfilter.CustomerFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import java.time.LocalDateTime;

@Configuration
@EnableMethodSecurity
public class CustomerConfig {

    private final ObjectMapper objectMapper;

    // ✅ ObjectMapper injected by Spring
    public CustomerConfig(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/auth/login").permitAll()
                        .requestMatchers("/api/customers/addcustomer").permitAll()
                        .anyRequest().authenticated()
                )

                .addFilterBefore(customerFilter(), UsernamePasswordAuthenticationFilter.class)

                // ✅ GLOBAL SECURITY EXCEPTION HANDLING
                .exceptionHandling(ex -> ex

                        // 🔐 401 - Unauthorized
                        .authenticationEntryPoint((request, response, authException) -> {

                            CustomerErrorResponse error = new CustomerErrorResponse();
                            error.setTimestamp(LocalDateTime.now());
                            error.setStatus(HttpStatus.UNAUTHORIZED.value());
                            error.setError("Unauthorized access");
                            error.setPath(request.getRequestURI());

                            response.setStatus(HttpStatus.UNAUTHORIZED.value());
                            response.setContentType("application/json");

                            objectMapper.writeValue(response.getOutputStream(), error);
                        })

                        // 🚫 403 - Forbidden
                        .accessDeniedHandler((request, response, accessDeniedException) -> {

                            CustomerErrorResponse error = new CustomerErrorResponse();
                            error.setTimestamp(LocalDateTime.now());
                            error.setStatus(HttpStatus.FORBIDDEN.value());
                            error.setError("Access Denied");
                            error.setPath(request.getRequestURI());

                            response.setStatus(HttpStatus.FORBIDDEN.value());
                            response.setContentType("application/json");

                            objectMapper.writeValue(response.getOutputStream(), error);
                        })
                );

        return http.build();
    }

    // ✅ JWT Filter Bean
    @Bean
    public CustomerFilter customerFilter() {
        return new CustomerFilter();
    }

    // ✅ Authentication Manager
    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }

    // ✅ Password Encoder
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
