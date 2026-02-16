package com.example.cognito.infrastructure.config;

import com.microsoft.aad.msal4j.PublicClientApplication;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.net.MalformedURLException;

@Configuration
public class EntraIdConfig {

    @Value("${spring.security.oauth2.client.registration.azure.client-id}")
    private String clientId;

    @Value("${spring.security.oauth2.client.provider.azure.issuer-uri}")
    private String authority;

    @Bean
    public PublicClientApplication publicClientApplication() throws MalformedURLException {
        return PublicClientApplication.builder(clientId)
                .authority(authority)
                .build();
    }
}
