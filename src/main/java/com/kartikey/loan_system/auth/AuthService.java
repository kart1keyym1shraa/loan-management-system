package com.kartikey.loan_system.auth;

public interface AuthService {

    User register(User user);

    String login(String email, String password);
}