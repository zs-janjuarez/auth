package com.example.cognito.infrastructure.adapter.out.azure;

import com.example.cognito.domain.model.AuthToken;
import com.microsoft.aad.msal4j.IAuthenticationResult;
import com.microsoft.aad.msal4j.PublicClientApplication;
import com.microsoft.aad.msal4j.UserNamePasswordParameters;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Date;
import java.util.concurrent.CompletableFuture;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EntraIdAdapterTest {

    @Mock
    private PublicClientApplication publicClientApplication;

    @InjectMocks
    private EntraIdAdapter entraIdAdapter;

    @Test
    void authenticate_shouldReturnAuthToken_whenAzureCallIsSuccessful() {
        // Arrange
        String username = "testuser@example.com";
        String password = "password123";
        String accessToken = "access-xyz";
        String idToken = "id-xyz";

        IAuthenticationResult authResult = mock(IAuthenticationResult.class);
        when(authResult.accessToken()).thenReturn(accessToken);
        when(authResult.idToken()).thenReturn(idToken);
        when(authResult.expiresOnDate()).thenReturn(new Date(System.currentTimeMillis() + 3600000));

        CompletableFuture<IAuthenticationResult> future = CompletableFuture.completedFuture(authResult);
        when(publicClientApplication.acquireToken(any(UserNamePasswordParameters.class))).thenReturn(future);

        // Act
        AuthToken result = entraIdAdapter.authenticate(username, password);

        // Assert
        assertNotNull(result);
        assertEquals(accessToken, result.getAccessToken());
        assertEquals(idToken, result.getIdToken());
    }
}
