package com.example.onlinelearning.controller;

import com.example.onlinelearning.model.User;
import com.example.onlinelearning.repository.UserRepository;
import com.example.onlinelearning.security.JwtService;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

record RegisterRequest(@NotBlank String name, @Email String email, @NotBlank String password){}
record AuthRequest(@Email String email, @NotBlank String password){}
record AuthResponse(String token){}

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserRepository userRepository;
    private final PasswordEncoder encoder;
    private final AuthenticationManager authManager;
    private final JwtService jwtService;

    public AuthController(UserRepository userRepository, PasswordEncoder encoder, AuthenticationManager authManager, JwtService jwtService) {
        this.userRepository = userRepository;
        this.encoder = encoder;
        this.authManager = authManager;
        this.jwtService = jwtService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req) {
        if (userRepository.existsByEmail(req.email())) return ResponseEntity.badRequest().body("Email already exists");
        var user = new User();
        user.setEmail(req.email());
        user.setName(req.name());
        user.setPassword(encoder.encode(req.password()));
        userRepository.save(user);
        var token = jwtService.generateToken(new org.springframework.security.core.userdetails.User(user.getEmail(), user.getPassword(), java.util.List.of()));
        return ResponseEntity.ok(new AuthResponse(token));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest req) {
        var auth = new UsernamePasswordAuthenticationToken(req.email(), req.password());
        authManager.authenticate(auth);
        var user = userRepository.findByEmail(req.email()).orElseThrow();
        var token = jwtService.generateToken(new org.springframework.security.core.userdetails.User(user.getEmail(), user.getPassword(), java.util.List.of()));
        return ResponseEntity.ok(new AuthResponse(token));
    }
}
