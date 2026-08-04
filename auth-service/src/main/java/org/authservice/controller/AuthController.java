package org.authservice.controller;

import lombok.RequiredArgsConstructor;
import org.authservice.dto.LoginRequest;
import org.authservice.dto.LoginResponse;
import org.authservice.dto.RegistrationRequest;
import org.authservice.dto.RegistrationResponse;
import org.authservice.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public RegistrationResponse register(@RequestBody RegistrationRequest request) {
        return authService.registerUser(request);
    }

    @PostMapping("/login")
    @ResponseStatus(HttpStatus.OK)
    public LoginResponse login(@RequestBody LoginRequest request){
        return authService.login(request);
    }

    @GetMapping("/userInfo")
    public Object currentUser(Authentication authentication){
        return authentication.getPrincipal();
    }
}
