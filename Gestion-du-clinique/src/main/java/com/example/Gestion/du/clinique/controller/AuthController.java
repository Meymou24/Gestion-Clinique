package com.example.Gestion.du.clinique.controller;

import com.example.Gestion.du.clinique.entity.user; // Attention à vos majuscules/minuscules selon votre projet
import com.example.Gestion.du.clinique.repository.UserRepository;
import com.example.Gestion.du.clinique.security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private AuthenticationManager authenticationManager;
    @PostMapping("/register")
public ResponseEntity<?> registerUser(@RequestBody user user) {
    // 1. On hache le mot de passe
    user.setPassword(passwordEncoder.encode(user.getPassword()));
    if (user.getRole() == null || user.getRole().isEmpty()) {
        user.setRole("PATIENT"); 
    } else {
        user.setRole(user.getRole().toUpperCase()); 
    }
    userRepository.save(user);
    return ResponseEntity.ok("Utilisateur enregistré avec le rôle : " + user.getRole());
}
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> loginRequest) {
        String username = loginRequest.get("username");
        String password = loginRequest.get("password");

        try {
            // 1. Demander à Spring Security de vérifier le couple Username / Password
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(username, password)
            );
            if (authentication.isAuthenticated()) {
                String token = jwtService.generateToken(username);
                Map<String, String> response = new HashMap<>();
                response.put("token", token);
                response.put("type", "Bearer");
                
                return ResponseEntity.ok(response);
            } else {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Authentification échouée.");
            }

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Identifiants incorrects : " + e.getMessage());
        }
    }
}
