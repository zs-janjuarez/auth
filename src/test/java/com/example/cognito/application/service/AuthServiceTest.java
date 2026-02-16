package com.example.cognito.application.service;

import com.example.cognito.application.port.out.IdentityProviderPort;
import com.example.cognito.domain.model.AuthToken;
import com.example.cognito.domain.model.UserCredentials;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private IdentityProviderPort identityProviderPort;

    @InjectMocks
    private AuthService authService;

    @Test
    void login_shouldReturnAuthToken_whenCredentialsAreValid() {
        // Arrange
        String username = "testuser";
        String password = "password123";
        UserCredentials credentials = new UserCredentials(username, password);
        AuthToken expectedToken = AuthToken.builder().accessToken("access-123").build();

        when(identityProviderPort.authenticate(username, password)).thenReturn(expectedToken);

        // Act
        AuthToken result = authService.login(credentials);

        // Assert
        assertNotNull(result);
        assertEquals("access-123", result.getAccessToken());
        verify(identityProviderPort).authenticate(username, password);
    }
}
