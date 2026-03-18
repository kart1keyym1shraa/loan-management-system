package com.kartikey.loan_system.auth;

import lombok.Data;

@Data
public class AuthRequest {
    private String email;
    private String password;
}