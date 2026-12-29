package com.example.jwtsecurity.dto;

public record AuthResponse(String tokenType, String accessToken, long expiresInSeconds) {}
