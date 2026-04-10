package com.skillswap.gateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

@EnableWebSecurity
@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http.csrf(AbstractHttpConfigurer::disable).authorizeHttpRequests(auth ->
        auth.anyRequest().permitAll()).build();
        //this is a temporary configuration to allow all requests without authentication. In production, you should configure it properly to secure your endpoints.
        //this is a conflict from feature branch. We will need to implement proper security later, but for now we will disable it to allow us to test the gateway and other services without having to worry about authentication and authorization.
    }

}
