// JwtResponse.java
package com.ilya.mitsoBlog.model;

public class JwtResponse {
    private String token;

    public JwtResponse(String token) {
        this.token = token;
    }

    // Геттер для token
    public String getToken() {
        return token;
    }

    // Сеттер для token (опционально, если понадобится)
    public void setToken(String token) {
        this.token = token;
    }
}