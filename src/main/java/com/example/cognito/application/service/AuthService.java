package com.example.cognito.application.service;

import com.example.cognito.application.port.in.LoginUseCase;
import com.example.cognito.application.port.out.IdentityProviderPort;
import com.example.cognito.domain.model.AuthToken;
import com.example.cognito.domain.model.UserCredentials;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Slf4j
@Service("cognitoAuthService")
public class AuthService implements LoginUseCase {

    private final IdentityProviderPort identityProviderPort;

    public AuthService(@Qualifier("cognitoAdapter") IdentityProviderPort identityProviderPort) {
        this.identityProviderPort = identityProviderPort;
    }

    @Override
    public AuthToken login(UserCredentials credentials) {
        log.info("Attempting login for user: {}", credentials.getUsername());
        return identityProviderPort.authenticate(credentials.getUsername(), credentials.getPassword());
    }
}
