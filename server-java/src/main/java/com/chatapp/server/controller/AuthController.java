package com.chatapp.server.controller;

import com.chatapp.server.entity.pg.User;
import com.chatapp.server.repository.pg.UserRepository;
import com.chatapp.server.security.JwtTokenProvider;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider tokenProvider;

    public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtTokenProvider tokenProvider) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.tokenProvider = tokenProvider;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, String> payload) {
        String email = payload.get("email");
        String password = payload.get("password");
        String displayName = payload.get("displayName");

        if (userRepository.findByEmail(email).isPresent()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Email already exists"));
        }

        User user = new User();
        user.setEmail(email);
        user.setPasswordHash(passwordEncoder.encode(password));
        user.setDisplayName(displayName);
        User savedUser = userRepository.save(user);
        
        String token = tokenProvider.generateToken(savedUser.getId(), savedUser.getEmail());
        
        return ResponseEntity.ok(Map.of("message", "User registered successfully", "user", savedUser, "token", token));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> payload) {
        String email = payload.get("email");
        String password = payload.get("password");

        Optional<User> userOpt = userRepository.findByEmail(email);
        if (userOpt.isPresent() && passwordEncoder.matches(password, userOpt.get().getPasswordHash())) {
            
            String token = tokenProvider.generateToken(userOpt.get().getId(), email);
            
            return ResponseEntity.ok(Map.of(
                "token", token,
                "user", userOpt.get()
            ));
        }

        return ResponseEntity.status(401).body(Map.of("error", "Invalid credentials"));
    }
    
    @GetMapping("/me")
    public ResponseEntity<?> me(@RequestAttribute(name="userId", required=false) String userId) {
         if(userId == null) return ResponseEntity.status(401).build();
         return userRepository.findById(userId)
                  .map(ResponseEntity::ok)
                  .orElse(ResponseEntity.notFound().build());
    }
}
