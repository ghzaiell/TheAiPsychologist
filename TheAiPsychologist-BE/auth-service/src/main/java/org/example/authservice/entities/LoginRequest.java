package org.example.authservice.entities;

import lombok.Data;

@Data
public class LoginRequest {
    private String username;
    private String password;
}
