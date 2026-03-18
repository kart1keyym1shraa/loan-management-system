package com.kartikey.loan_system.auth;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
public class AuthResponse {
    private String accessToken;
    private String refreshToken;
}