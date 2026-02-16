package com.example.cognito.application.port.out;

import com.example.cognito.domain.model.AuthToken;

public interface IdentityProviderPort {
    AuthToken authenticate(String username, String password);
}
