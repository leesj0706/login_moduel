package com.login.moduel.global.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityWebFilterChain springSecurityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // CSRF 비활성화

                .formLogin(form -> form.disable()) // Security에서 사용하는 폼 로그인 비활성화

                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers("/register").permitAll() // /register 요청은 누구나 허용
                        .anyRequest().authenticated()             // 나머지 요청은 인증 필요
                );
        return http.build();
    }
}
