package com.alexis.apijwt.auth;

import com.example.jwt.security.JwtUtil;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtUtil jwtUtil;
    private final SimpleUserService userService;

    public AuthController(JwtUtil jwtUtil, SimpleUserService userService) {
        this.jwtUtil = jwtUtil;
        this.userService = userService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody @Valid AuthRequest req) {
        boolean ok = userService.checkCredentials(req.username(), req.password());
        if (!ok) {
            return ResponseEntity.status(401).body(Map.of("error", "Credenciales inválidas"));
        }
        String token = jwtUtil.generateToken(req.username());
        return ResponseEntity.ok(Map.of("token", token));
    }

    // DTO record
    public record AuthRequest(String username, String password) {}
}