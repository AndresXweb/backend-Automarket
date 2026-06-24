package com.auto_market.service;

import com.auto_market.dto.AuthResponseDto;
import com.auto_market.dto.LoginDto;
import com.auto_market.dto.RegisterUsuarioDto;
import com.auto_market.dto.ForgotPasswordDto; // NUEVO
import com.auto_market.dto.ResetPasswordDto; // NUEVO

public interface AuthService {
    String register(RegisterUsuarioDto dto);
    AuthResponseDto login(LoginDto dto);

    // --- NUEVOS MÉTODOS PARA RECUPERACIÓN DE CONTRASEÑA ---
    void enviarCorreoRecuperacion(ForgotPasswordDto dto);
    void cambiarPassword(ResetPasswordDto dto);
}