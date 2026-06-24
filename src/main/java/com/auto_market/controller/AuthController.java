package com.auto_market.controller;

import com.auto_market.dto.AuthResponseDto;
import com.auto_market.dto.LoginDto;
import com.auto_market.dto.RegisterUsuarioDto;
import com.auto_market.dto.ForgotPasswordDto; // NUEVO
import com.auto_market.dto.ResetPasswordDto; // NUEVO
import com.auto_market.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody @Valid RegisterUsuarioDto dto) {
        return ResponseEntity.ok(authService.register(dto));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDto> login(@RequestBody @Valid LoginDto dto) {
        return ResponseEntity.ok(authService.login(dto));
    }

    // --- NUEVOS ENDPOINTS PARA RECUPERACIÓN ---

    @PostMapping("/forgot-password")
    public ResponseEntity<String> forgotPassword(@RequestBody @Valid ForgotPasswordDto dto) {
        authService.enviarCorreoRecuperacion(dto);
        return ResponseEntity.ok("Correo de recuperación enviado");
    }

    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(@RequestBody @Valid ResetPasswordDto dto) {
        authService.cambiarPassword(dto);
        return ResponseEntity.ok("Contraseña actualizada con éxito");
    }
}