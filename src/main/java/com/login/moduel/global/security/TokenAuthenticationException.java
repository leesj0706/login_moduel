package com.login.moduel.global.security;

import com.login.moduel.global.exception.ServiceException;

public class TokenAuthenticationException extends ServiceException {
    private final TokenErrorType tokenErrorType;

    public TokenAuthenticationException(TokenErrorType tokenErrorType, String message) {
        super("401-1", message);
        this.tokenErrorType = tokenErrorType;
    }



    public TokenErrorType getTokenErrorType() {
        return tokenErrorType;
    }

    public enum TokenErrorType{
        EXPIRED,
        INVALID
    }
}
