package com.login.moduel.global.security;

import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;

@Component
public class JwtProvider {

    private final SecretKey secretKey;
    private final long atExpirationInMs;
    private final long rtExpirationInMs;

    public JwtProvider( // 위 변수들 초기호하하는 생성자
            @Value("${jwt.secret}") String secretKey,
            @Value("${jwt.access-token-expiration}") long atExpirationInMs,
            @Value("${jwt.refresh-token-expiration}") long rtExpirationInMs) {
        this.secretKey = Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8)); //HMAC사용
        this.atExpirationInMs = atExpirationInMs;
        this.rtExpirationInMs = rtExpirationInMs;
    }

    
}
