package com.ride.discoveryservice.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.Customizer;

/**
 * Production-ready Security configuration for Discovery Service (Eureka Server).
 * Implements role-based access control with Basic Authentication.
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Value("${spring.security.user.name:admin}")
    private String eurekaUsername;

    @Value("${spring.security.user.password:secure_password_change_me}")
    private String eurekaPassword;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
        UserDetails adminUser = User.builder()
                .username(eurekaUsername)
                .password(passwordEncoder.encode(eurekaPassword))
                .roles("ADMIN", "EUREKA_ADMIN")
                .build();

        UserDetails readOnlyUser = User.builder()
                .username("viewer")
                .password(passwordEncoder.encode("viewer_password_change_me"))
                .roles("VIEWER")
                .build();

        return new InMemoryUserDetailsManager(adminUser, readOnlyUser);
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
            )
            .csrf(AbstractHttpConfigurer::disable)
            .authorizeHttpRequests(authz -> authz
                // Allow public access to health endpoint
                .requestMatchers("/actuator/health", "/actuator/health/**").permitAll()
                // Require ADMIN or EUREKA_ADMIN role for Eureka endpoints
                .requestMatchers("/eureka/**").hasAnyRole("ADMIN", "EUREKA_ADMIN")
                // Require ADMIN role for actuator endpoints
                .requestMatchers("/actuator/**").hasRole("ADMIN")
                // Allow public access to static resources
                .requestMatchers("/", "/css/**", "/js/**", "/images/**").permitAll()
                // Require authentication for all other requests
                .anyRequest().authenticated()
            )
            .httpBasic(Customizer.withDefaults())
            .headers(headers -> headers
                .frameOptions(frameOptions -> frameOptions.disable())
            );

        return http.build();
    }
}


