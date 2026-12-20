package com.example.TrailProject.Config;

import java.util.UUID;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class ApiSecurityConfig {
    @Bean
    UserDetailsService users(
            @Value("${API_AUTH_ENABLED:false}") boolean enabled,
            @Value("${API_USERNAME:demo}") String username,
            @Value("${API_PASSWORD:}") String password) {
        if (enabled && (username.isBlank() || password.isBlank())) {
            throw new IllegalStateException("API_USERNAME and API_PASSWORD are required when authentication is enabled");
        }
        String secret = password.isBlank() ? UUID.randomUUID().toString() : password;
        return new InMemoryUserDetailsManager(User.withUsername(username)
            .password("{bcrypt}" + new BCryptPasswordEncoder().encode(secret)).roles("USER").build());
    }

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http,
            @Value("${API_AUTH_ENABLED:false}") boolean enabled) throws Exception {
        http.csrf(csrf -> csrf.disable())
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
        if (enabled) {
            http.authorizeHttpRequests(auth -> auth
                    .requestMatchers("/fetch", "/swagger-ui.html", "/swagger-ui/**", "/v3/api-docs/**")
                    .permitAll().anyRequest().authenticated())
                .httpBasic(Customizer.withDefaults());
        } else {
            http.authorizeHttpRequests(auth -> auth.anyRequest().permitAll());
        }
        return http.build();
    }
}
