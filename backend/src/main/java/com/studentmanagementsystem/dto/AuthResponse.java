package com.studentmanagementsystem.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record AuthResponse(
        @JsonProperty("token") String accessToken,
        @JsonProperty("refreshToken") String refreshToken,
        @JsonProperty("expiresIn") long expiresIn) {

    public static AuthResponse of(String accessToken, String refreshToken, long expiresIn) {
        return new AuthResponse(accessToken, refreshToken, expiresIn);
    }
}