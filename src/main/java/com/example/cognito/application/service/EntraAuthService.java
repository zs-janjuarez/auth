package com.example.cognito.application.service;

import com.example.cognito.application.port.in.LoginUseCase;
import com.example.cognito.application.port.out.IdentityProviderPort;
import com.example.cognito.domain.model.AuthToken;
import com.example.cognito.domain.model.UserCredentials;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Slf4j
@Service("entraAuthService")
public class EntraAuthService implements LoginUseCase {

    private final IdentityProviderPort identityProviderPort;

    public EntraAuthService(@Qualifier("entraIdAdapter") IdentityProviderPort identityProviderPort) {
        this.identityProviderPort = identityProviderPort;
    }

    @Override
    public AuthToken login(UserCredentials credentials) {
        log.info("Attempting Azure login for user: {}", credentials.getUsername());
        return identityProviderPort.authenticate(credentials.getUsername(), credentials.getPassword());
    }
}
