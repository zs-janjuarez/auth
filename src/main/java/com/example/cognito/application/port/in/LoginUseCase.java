package com.example.cognito.application.port.in;

import com.example.cognito.domain.model.AuthToken;
import com.example.cognito.domain.model.UserCredentials;

public interface LoginUseCase {
    AuthToken login(UserCredentials credentials);
}
