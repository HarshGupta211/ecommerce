package org.authservice.service;

import org.authservice.dto.LoginRequest;
import org.authservice.dto.LoginResponse;
import org.authservice.dto.RegistrationRequest;
import org.authservice.dto.RegistrationResponse;

public interface AuthService {
    RegistrationResponse registerUser(RegistrationRequest request);

    LoginResponse login(LoginRequest request);
}
