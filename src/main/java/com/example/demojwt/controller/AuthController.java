package com.example.demojwt.controller;

import com.example.demojwt.dto.LoginRequest;
import com.example.demojwt.dto.LoginResponse;
import com.example.demojwt.service.JwtService;
import com.example.demojwt.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final JwtService jwtService;
    private final UserService userService;

    public AuthController(JwtService jwtService, UserService userService) {
        this.jwtService = jwtService;
        this.userService = userService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        try {
            // Validar credenciales
            if (userService.validateUser(loginRequest.getUsername(), loginRequest.getPassword())) {
                // Obtener detalles del usuario
                UserDetails userDetails = userService.loadUserByUsername(loginRequest.getUsername());

                // Generar token JWT
                String token = jwtService.generateToken(userDetails);

                // Retornar respuesta con token
                LoginResponse response = new LoginResponse(token, loginRequest.getUsername());
                return ResponseEntity.ok(response);
            } else {
                return ResponseEntity.status(401).body("Credenciales inválidas");
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error interno del servidor");
        }
    }
}
