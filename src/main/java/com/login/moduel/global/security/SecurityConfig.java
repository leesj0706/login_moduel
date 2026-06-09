package com.login.moduel.global.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
public class SecurityConfig {

    private List<String> allowedOriginPatterns = List.of(
            "http://localhost:5173",
            "http://localhost:5174",
            "http://localhost:5175",
            "http://localhost:5176",
            "http://localhost:5177",
            "http://localhost:5178",
            "http://localhost:5179"
    );

    @Bean
    public SecurityFilterChain springSecurityFilterChain(HttpSecurity http, CorsConfigurationSource corsConfigurationSource) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable) // CSRF 비활성화
                .formLogin(AbstractHttpConfigurer::disable) // Security에서 사용하는 폼 로그인 비활성화
                .httpBasic(AbstractHttpConfigurer::disable) // HTTP Basic 인증 로그인 비활성화
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) // 세션 사용 안함
                .cors(cors -> cors.configurationSource(corsConfigurationSource))
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers("/register").permitAll() // /register 요청은 누구나 허용
                        .anyRequest().authenticated()             // 나머지 요청은 인증 필요
                );
        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOriginPatterns(allowedOriginPatterns); // 모든 출처 허용
        configuration.setAllowedMethods(List.of("GET", "POST", "PATCH", "PUT", "DELETE", "OPTIONS")); // 모든 HTTP 메서드 허용
        configuration.addAllowedHeader("*"); // 모든 헤더 허용
        configuration.setAllowCredentials(true); // 토큰이나 쿠키같은거 보낼 수 있음
        configuration.setExposedHeaders(List.of("Authorization")); //auth헤더 허용
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration); // 모든 경로에 CORS 설정 적용
        return source;
    }

    /*
    addAllowedOriginPatterns 안쓰고 setAllowedOriginPatterns를 쓰는 이유
    addAllowed로 *이렇게 모든 경로를 허용하고 토큰이나 쿠키를 쓰기위해 AllowCredentials를 같이 쓰면 터짐
    setAllowed를 쓰면 *(외일드가드 패턴?)을 쓸 수 있게 해줌 그래서 사용한다고 함

    setExposedHeaders의 기능
    프론트로 헤더에 jwt토큰을 넣어서 기본적인 정보 외에 추가적인정보는 암호화되서 숨겨진다고 함
    그래서 프론트에서 헤더에 토큰이 안보이는 경우도 나올 수 있다고해서 프론트에서 토큰을 열 수 있게 해달라고 요청?하는것
     */
}
