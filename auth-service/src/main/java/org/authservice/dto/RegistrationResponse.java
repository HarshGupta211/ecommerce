package org.authservice.dto;

import java.util.UUID;

public record RegistrationResponse(UUID userId, String email, String role) {
}
