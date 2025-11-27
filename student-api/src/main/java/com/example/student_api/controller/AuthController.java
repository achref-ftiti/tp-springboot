package com.example.student_api.controller;

import com.example.student_api.entity.AppUser;
import com.example.student_api.repository.AppUserRepository;
import com.example.student_api.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {
    @Autowired private AuthenticationManager authManager;
    @Autowired private JwtUtil jwtUtil;
    @Autowired private PasswordEncoder encoder;
    @Autowired private AppUserRepository repo;
    @PostMapping("/register")
    public AppUser register(@RequestBody AppUser user) {
        user.setPassword(encoder.encode(user.getPassword()));
        return repo.save(user);
    }
    @PostMapping("/login")
    public Map<String, String> login(@RequestBody AppUser user) {
        try {
            // Tentative d'authentification
            authManager.authenticate(
                    new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword())
            );
        } catch (BadCredentialsException e) {
            throw new RuntimeException("Invalid username or password"); // Angular reçoit 401
        }

        // Générer JWT si authentification réussie
        String token = jwtUtil.generateToken(user.getUsername());
        return Map.of("token", token);
    }

}
