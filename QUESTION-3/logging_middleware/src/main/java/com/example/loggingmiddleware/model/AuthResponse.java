package com.example.loggingmiddleware.model;

public class AuthResponse {

    private String access_token;

    public AuthResponse() {
    }

    public String getAccess_token() {
        return access_token;
    }

    public void setAccess_token(String access_token) {
        this.access_token = access_token;
    }
}