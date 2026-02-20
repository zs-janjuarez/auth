package com.example.cognito.infrastructure.adapter.in.web;

import com.example.cognito.application.port.in.LoginUseCase;
import com.example.cognito.application.service.AuthService;
import com.example.cognito.domain.model.AuthToken;
import com.example.cognito.domain.model.UserCredentials;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Authentication", description = "Authentication endpoints")
public class AuthController {

    private static final Logger log = LoggerFactory.getLogger(AuthController.class);

    @Qualifier("cognitoAuthService")
    private final LoginUseCase loginUseCase;

    public AuthController(@Qualifier("cognitoAuthService") LoginUseCase loginUseCase) {
        this.loginUseCase = loginUseCase;
    }

    @Operation(summary = "Login User", description = "Authenticates a user against AWS Cognito and returns tokens")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully authenticated"),
            @ApiResponse(responseCode = "401", description = "Invalid credentials"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @PostMapping("/login")
    public ResponseEntity<AuthToken> login(@RequestBody UserCredentials credentials) {
        log.info("Login cognito User");
        log.error("Attempting login for user: {}", credentials.getUsername());
        AuthToken token = loginUseCase.login(credentials);
        return ResponseEntity.ok(token);
    }
}
