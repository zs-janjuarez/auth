package com.example.cognito.infrastructure.adapter.in.web;

import com.example.cognito.application.port.in.LoginUseCase;
import com.example.cognito.domain.model.AuthToken;
import com.example.cognito.domain.model.UserCredentials;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Azure Authentication", description = "Azure Entra ID Authentication endpoints")
public class EntraIdController {

    private final LoginUseCase loginUseCase;

    public EntraIdController(@Qualifier("entraAuthService") LoginUseCase loginUseCase) {
        this.loginUseCase = loginUseCase;
    }

    @Operation(summary = "Login User via Azure", description = "Authenticates a user against Azure Entra ID and returns tokens")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully authenticated"),
            @ApiResponse(responseCode = "401", description = "Invalid credentials"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @PostMapping("/entra-login")
    public ResponseEntity<AuthToken> login(@RequestBody UserCredentials credentials) {
        AuthToken token = loginUseCase.login(credentials);
        return ResponseEntity.ok(token);
    }
}
