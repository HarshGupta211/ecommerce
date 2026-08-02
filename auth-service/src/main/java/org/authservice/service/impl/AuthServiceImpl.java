package org.authservice.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.authservice.dto.LoginRequest;
import org.authservice.dto.LoginResponse;
import org.authservice.dto.RegistrationRequest;
import org.authservice.dto.RegistrationResponse;
import org.authservice.entity.Role;
import org.authservice.entity.User;
import org.authservice.exception.InvalidCredentialsException;
import org.authservice.exception.UserAlreadyExistsException;
import org.authservice.repository.UserRepository;
import org.authservice.security.JwtService;
import org.authservice.service.AuthService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    private final JwtService jwtService;

    @Override
    public RegistrationResponse registerUser(RegistrationRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new UserAlreadyExistsException(request.email());
        }

        User user = new User();
        user.setId(UUID.randomUUID());
        user.setFirstName(request.firstName());
        user.setLastName(request.lastName());
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setRole(Role.CUSTOMER);
        user.setEnabled(true);
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());

        userRepository.save(user);

        return new RegistrationResponse(
                user.getId(),
                user.getEmail(),
                user.getRole().name()
        );
    }

    @Override
    public LoginResponse login(LoginRequest request){
        User user = userRepository.findByEmail(request.email())
                        .orElseThrow(
                                InvalidCredentialsException::new);


        if(!passwordEncoder.matches(request.password(), user.getPassword())){
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwtService.generateToken(user.getEmail());
        return new LoginResponse(
                token,
                "Bearer",
                3600
        );
    }
}
