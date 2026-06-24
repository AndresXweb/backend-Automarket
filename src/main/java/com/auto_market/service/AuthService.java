package com.auto_market.service;

import com.auto_market.dto.AuthResponseDto;
import com.auto_market.dto.LoginDto;
import com.auto_market.dto.RegisterUsuarioDto;

public interface AuthService {
    String register(RegisterUsuarioDto dto);
    AuthResponseDto login(LoginDto dto);
}