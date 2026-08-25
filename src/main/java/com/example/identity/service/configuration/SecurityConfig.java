package com.example.identity.service.configuration;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.web.SecurityFilterChain;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final String[] PUBLIC_ENDPOINTS = {"/auth/token","/auth/introspect","/users"};

    @Value("${jwt.signerkey}")
    private String signerkey;

//    @Bean
//    public SecurityFilterChain filterChain(HttpSecurity httpSecurity) throws Exception {
//        httpSecurity.authorizeHttpRequests(request ->
//                request.requestMatchers(HttpMethod.POST, "/auth/token", "/auth/introspect").permitAll()
//                        .requestMatchers(HttpMethod.POST, "/users").permitAll()
//                        .anyRequest().authenticated());
//        httpSecurity.csrf(AbstractHttpConfigurer::disable); //tắt cơ chế bảo vệ của sercurity
//        return httpSecurity.build();
//    }
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity.authorizeHttpRequests(request ->
                request.requestMatchers(HttpMethod.POST, PUBLIC_ENDPOINTS).permitAll()
                        .anyRequest().authenticated());


        httpSecurity.oauth2ResourceServer(oauth2->
                    oauth2.jwt(jwtConfigurer -> jwtConfigurer.decoder(jwtDecoder()))
                );

        httpSecurity.csrf(AbstractHttpConfigurer::disable); //tắt cơ chế bảo vệ của sercurity
        return httpSecurity.build();
    }
    @Bean
    JwtDecoder  jwtDecoder() {
        SecretKeySpec secretKeySpec= new SecretKeySpec(signerkey.getBytes(), "HS512");

         return NimbusJwtDecoder.withSecretKey(secretKeySpec)
                 .macAlgorithm(MacAlgorithm.HS512)
                 .build();

    }


}