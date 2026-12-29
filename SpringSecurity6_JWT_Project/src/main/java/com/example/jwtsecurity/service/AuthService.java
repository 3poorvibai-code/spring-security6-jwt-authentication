package com.example.jwtsecurity.service;

import com.example.jwtsecurity.dto.*;
import com.example.jwtsecurity.model.AppUser;
import com.example.jwtsecurity.model.Role;
import com.example.jwtsecurity.repository.UserRepository;
import com.example.jwtsecurity.security.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.*;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder,
                       AuthenticationManager authenticationManager, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    public void register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.username())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username is already registered.");
        }
        AppUser user = new AppUser(request.username(),
                passwordEncoder.encode(request.password()), Role.USER);
        userRepository.save(user);
    }

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.username(), request.password()));
        var userDetails = User.withUsername(request.username())
                .password("")
                .authorities("ROLE_USER")
                .build();
        String token = jwtService.generateToken(userDetails);
        return new AuthResponse("Bearer", token, jwtService.getExpirationSeconds());
    }
}
