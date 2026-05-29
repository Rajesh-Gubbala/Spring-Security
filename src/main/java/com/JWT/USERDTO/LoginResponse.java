package com.JWT.USERDTO;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class LoginResponse {
    private String token;
    private long expiresIn;

    public LoginResponse() {
    }

    public LoginResponse setToken(String token) {
        this.token = token;
        return this;
    }

    public LoginResponse setExpiresIn(long expiresIn) {
        this.expiresIn = expiresIn;
        return this;
    }

    // Getters (optional)
    public String getToken() {
        return token;
    }

    public long getExpiresIn() {
        return expiresIn;
    }
}

