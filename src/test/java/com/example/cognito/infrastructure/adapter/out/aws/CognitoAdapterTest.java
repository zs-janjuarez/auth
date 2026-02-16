package com.example.cognito.infrastructure.adapter.out.aws;

import com.example.cognito.domain.model.AuthToken;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;
import software.amazon.awssdk.services.cognitoidentityprovider.CognitoIdentityProviderClient;
import software.amazon.awssdk.services.cognitoidentityprovider.model.AuthenticationResultType;
import software.amazon.awssdk.services.cognitoidentityprovider.model.InitiateAuthRequest;
import software.amazon.awssdk.services.cognitoidentityprovider.model.InitiateAuthResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CognitoAdapterTest {

    @Mock
    private CognitoIdentityProviderClient cognitoClient;

    @InjectMocks
    private CognitoAdapter cognitoAdapter;

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(cognitoAdapter, "clientId", "test-client-id");
    }

    @Test
    void authenticate_shouldReturnAuthToken_whenCognitoCallIsSuccessful() {
        // Arrange
        String username = "testuser";
        String password = "password123";
        String accessToken = "access-xyz";

        AuthenticationResultType authResult = AuthenticationResultType.builder()
                .accessToken(accessToken)
                .idToken("id-xyz")
                .refreshToken("refresh-xyz")
                .expiresIn(3600)
                .tokenType("Bearer")
                .build();

        InitiateAuthResponse response = InitiateAuthResponse.builder()
                .authenticationResult(authResult)
                .build();

        when(cognitoClient.initiateAuth(any(InitiateAuthRequest.class))).thenReturn(response);

        // Act
        AuthToken result = cognitoAdapter.authenticate(username, password);

        // Assert
        assertNotNull(result);
        assertEquals(accessToken, result.getAccessToken());
    }
}
