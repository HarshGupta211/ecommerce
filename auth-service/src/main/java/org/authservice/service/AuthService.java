package org.authservice.service;

import org.authservice.dto.RegistrationRequest;
import org.authservice.dto.RegistrationResponse;

public interface AuthService {
    RegistrationResponse registerUser(RegistrationRequest request);
}
