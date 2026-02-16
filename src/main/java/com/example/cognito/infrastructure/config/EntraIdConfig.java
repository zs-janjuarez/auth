package com.example.cognito.infrastructure.config;

import com.microsoft.aad.msal4j.PublicClientApplication;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.net.MalformedURLException;

@Configuration
public class EntraIdConfig {

    @Value("${azure.activedirectory.client-id}")
    private String clientId;

    @Value("${azure.activedirectory.authority}")
    private String authority;

    @Bean
    public PublicClientApplication publicClientApplication() throws MalformedURLException {
        return PublicClientApplication.builder(clientId)
                .authority(authority)
                .build();
    }
}
