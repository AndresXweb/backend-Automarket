package com.auto_market.controller;

import com.auto_market.dto.AuthResponseDto;
import com.auto_market.dto.LoginDto;
import com.auto_market.dto.RegisterUsuarioDto;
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
}