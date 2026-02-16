package com.example.cognito.infrastructure.adapter.out.aws;

import com.example.cognito.application.port.out.IdentityProviderPort;
import com.example.cognito.domain.model.AuthToken;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.services.cognitoidentityprovider.CognitoIdentityProviderClient;
import software.amazon.awssdk.services.cognitoidentityprovider.model.AuthFlowType;
import software.amazon.awssdk.services.cognitoidentityprovider.model.AuthenticationResultType;
import software.amazon.awssdk.services.cognitoidentityprovider.model.InitiateAuthRequest;
import software.amazon.awssdk.services.cognitoidentityprovider.model.InitiateAuthResponse;

import java.util.Map;

@Slf4j
@Component("cognitoAdapter")
@RequiredArgsConstructor
public class CognitoAdapter implements IdentityProviderPort {

    private final CognitoIdentityProviderClient cognitoClient;

    @Value("${aws.cognito.client-id}")
    private String clientId;

    @Override
    public AuthToken authenticate(String username, String password) {
        log.info("Authenticating user {} via Cognito", username);

        Map<String, String> authParams = Map.of(
                "USERNAME", username,
                "PASSWORD", password);

        InitiateAuthRequest authRequest = InitiateAuthRequest.builder()
                .clientId(clientId)
                .authFlow(AuthFlowType.USER_PASSWORD_AUTH)
                .authParameters(authParams)
                .build();

        try {
            InitiateAuthResponse response = cognitoClient.initiateAuth(authRequest);
            AuthenticationResultType result = response.authenticationResult();

            return AuthToken.builder()
                    .accessToken(result.accessToken())
                    .idToken(result.idToken())
                    .refreshToken(result.refreshToken())
                    .expiresIn(result.expiresIn())
                    .tokenType(result.tokenType())
                    .build();

        } catch (Exception e) {
            log.error("Cognito authentication failed", e);
            throw new RuntimeException("Authentication failed: " + e.getMessage());
        }
    }
}
