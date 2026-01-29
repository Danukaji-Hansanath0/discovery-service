//package com.ride.discoveryservice.config;
//
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.boot.actuate.autoconfigure.web.server.ManagementPortType;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
//import org.springframework.security.web.SecurityFilterChain;
//import org.springframework.context.annotation.Bean;
//import org.springframework.security.config.Customizer;
//
///**
// * Eureka Server Security Configuration.
// * Configures security for Eureka dashboard and API endpoints.
// *
// * Features:
// * - Basic authentication for dashboard access
// * - Role-based access control for registry management
// * - CSRF protection
// * - HTTP security headers
// *
// * Default Credentials:
// * - Username: admin
// * - Password: admin123
// */
//@Slf4j
//@Configuration
//@EnableWebSecurity
//public class EurekaServerConfig {
//
//    /**
//     * Configure HTTP security for Eureka endpoints.
//     */
//    // @Bean
//    // public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//    //     http
//    //         .csrf(AbstractHttpConfigurer::disable)
//    //         .authorizeHttpRequests(authorize -> authorize
//    //             .requestMatchers("/eureka/**").hasRole("ADMIN")
//    //             .requestMatchers("/actuator/**").hasRole("ADMIN")
//    //             .requestMatchers("/actuator/health/**").permitAll()
//    //             .anyRequest().authenticated()
//    //         )
//    //         .httpBasic(Customizer.withDefaults())
//    //         .headers(headers -> headers
//    //             .frameOptions(frameOptions -> frameOptions.disable())
//    //         );
//    //
//    //     log.info("Eureka Server Security Configuration applied");
//    //     return http.build();
//    // }
//}
//
//
