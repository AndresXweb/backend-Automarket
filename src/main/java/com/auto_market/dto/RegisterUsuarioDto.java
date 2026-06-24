package com.auto_market.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.time.LocalDate;

@Data
public class RegisterUsuarioDto {

    // --- Datos Básicos ---
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @Email(message = "Debe ser un correo válido")
    @NotBlank(message = "El correo es obligatorio")
    private String correo;

    @NotBlank(message = "La contraseña es obligatoria")
    @Size(min = 8, message = "La contraseña debe tener al menos 8 caracteres")
    private String password;

    // --- Datos de Identificación (Necesarios para la relación en BD) ---
    @NotNull(message = "El tipo de documento es obligatorio")
    private Long tipoDocumentoId;

    // --- Datos de Contacto y Perfil ---
    @NotBlank(message = "El teléfono es obligatorio")
    private String telefono;

    private String whatsapp; // Opcional

    @NotNull(message = "La fecha de nacimiento es obligatoria")
    @Past(message = "Ingrese una fecha de nacimiento válida")
    private LocalDate fechaNacimiento;

    @NotNull(message = "La fecha de expedición es obligatoria")
    @Past(message = "Ingrese una fecha de expedición válida")
    private LocalDate fechaExpedicion;
}