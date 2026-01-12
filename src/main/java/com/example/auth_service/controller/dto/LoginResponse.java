package com.example.auth_service.controller.dto;

public record LoginResponse(String accessToken, Long expiresIn) {
}
