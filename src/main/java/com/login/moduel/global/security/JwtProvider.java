package com.login.moduel.global.security;

import com.login.moduel.domain.member.entity.Member;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtProvider {

    private static final String ROLE_CLAIM = "role";
    private static final String TOKEN_TYPE_CLAIM = "tokenType";
    private static final String ACCESS_TOKEN_TYPE = "ACCESS";
    private static final String REFRESH_TOKEN_TYPE = "REFRESH";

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

    private String generateToken(Member member,long expirationInMs, String tokenType){
        Date now = new Date();
        Date expiration = new Date(now.getTime() + expirationInMs);

        return Jwts.builder() //일반 빌더를 안쓰는 이유: 일반 빌더는 객체만 생성하지만 jwt빌더는 페이로드, 시그니쳐, 헤더 이렇게 3개의 .으로 만들어줌
                .subject(String.valueOf(member.getId()))//페이로드에 들어갈 정보, 여기서는 회원의 id
                .claim("email", member.getEmail())//페이로드에 들어갈 정보, 여기서는 회원의 email
                .claim(TOKEN_TYPE_CLAIM, tokenType) // 토큰 타입을 클레임에 추가
                .issuedAt(now)//생성시간
                .expiration(expiration)//삭제시간
                .signWith(secretKey)//암호화
                .compact();
    }

    public String generateAccessToken(Member member){ //at생성
        return generateToken(member, atExpirationInMs, ACCESS_TOKEN_TYPE);
    }

    public String generateRefreshToken(Member member){ //rt생성
        return generateToken(member, rtExpirationInMs, REFRESH_TOKEN_TYPE);
    }

    public AccessTokenPayload getAccessTokenPayload(String token){ //토큰에서 사용자 정보 추출
        Claims claims = parseClaims(token);
        return new AccessTokenPayload(parseMemberId(claims));
    }

    private Claims parseClaims(String token){
        try{
            return Jwts.parser()
                    .verifyWith(secretKey)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
        } catch (ExpiredJwtException e) {
            throw new TokenAuthenticationException(TokenErrorType.EXPIRED, "만료된 토큰입니다.");
        } catch (JwtException | IllegalArgumentException e) {
            throw new TokenAuthenticationException(TokenErrorType.INVALID, "유효하지 않은 토큰입니다.");
        }
        }
    }

    public record AccessTokenPayload(Member memberId){}
}
