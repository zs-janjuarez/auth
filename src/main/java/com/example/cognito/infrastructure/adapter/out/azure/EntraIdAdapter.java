package com.example.cognito.infrastructure.adapter.out.azure;

import com.example.cognito.application.port.out.IdentityProviderPort;
import com.example.cognito.domain.model.AuthToken;
import com.microsoft.aad.msal4j.IAuthenticationResult;
import com.microsoft.aad.msal4j.PublicClientApplication;
import com.microsoft.aad.msal4j.UserNamePasswordParameters;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.Set;

@Slf4j
@Component("entraIdAdapter")
@RequiredArgsConstructor
public class EntraIdAdapter implements IdentityProviderPort {

    private final PublicClientApplication publicClientApplication;

    @Override
    public AuthToken authenticate(String username, String password) {
        log.info("Authenticating user {} via Azure Entra ID", username);

        Set<String> scopes = Collections.singleton("User.Read");

        UserNamePasswordParameters parameters = UserNamePasswordParameters.builder(
                scopes,
                username,
                password.toCharArray())
                .build();

        try {
            IAuthenticationResult result = publicClientApplication.acquireToken(parameters).join();

            return AuthToken.builder()
                    .accessToken(result.accessToken())
                    .idToken(result.idToken())
                    .expiresIn((int) result.expiresOnDate().getTime() / 1000) // Approximation
                    .tokenType("Bearer")
                    .build();

        } catch (Exception e) {
            log.error("Azure Entra ID authentication failed", e);
            throw new RuntimeException("Authentication failed: " + e.getMessage());
        }
    }
}
