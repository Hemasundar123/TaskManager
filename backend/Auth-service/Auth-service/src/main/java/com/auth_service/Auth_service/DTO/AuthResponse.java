package com.auth_service.Auth_service.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Set;

@Data
@AllArgsConstructor
public class AuthResponse {

    private String token;
    private String username;
    private String email;
    private Set<String> roles;

    public AuthResponse(String token, String username, String email) {
    }
}
