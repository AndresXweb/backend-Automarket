package com.auto_market.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthResponseDto {
    private String token;
    private String nombre;
    private String tipoUsuario;
    private String mensaje;
}