package com.example.cognito.application.service;

import com.example.cognito.application.port.in.LoginUseCase;
import com.example.cognito.application.port.out.IdentityProviderPort;
import com.example.cognito.domain.model.AuthToken;
import com.example.cognito.domain.model.UserCredentials;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service("cognitoAuthService")
public class AuthService implements LoginUseCase {

    private static final Logger log = LoggerFactory.getLogger(AuthService.class);

    @Qualifier("cognitoAdapter")
    private final IdentityProviderPort identityProviderPort;

    public AuthService(@Qualifier("cognitoAdapter") IdentityProviderPort identityProviderPort) {
        this.identityProviderPort = identityProviderPort;
    }

    @Override
    public AuthToken login(UserCredentials credentials) {
        log.info("Attempting login for user: {}", credentials.getUsername());
        log.error("Attempting login for user: {}", credentials.getUsername());
        System.out.println("LOGGER CLASS: " + log.getClass());
        return identityProviderPort.authenticate(credentials.getUsername(), credentials.getPassword());
    }
}
