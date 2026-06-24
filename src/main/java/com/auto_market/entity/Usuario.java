package com.auto_market.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*; // Importamos Lombok
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.Collection;
import java.util.List;
import java.time.LocalDate;
import java.time.LocalDateTime; // IMPORTANTE: Agregado para la hora de expiración

@Entity
@Table(name = "usuarios")
@Data // Genera getters, setters, equals, hashCode, toString automáticamente
@NoArgsConstructor
@AllArgsConstructor
public class Usuario implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    @NotBlank(message = "El nombre es Obligatorio")
    private String nombre;

    @Email(message = "Ingresar email valido")
    @NotBlank(message = "El email es obligatorio")
    private String email;

    @NotBlank(message = "La contraseña es obligatoria")
    // Nota: La base de datos debe tener longitud suficiente (ej. 255) para el hash
    @Column(length = 255)
    private String password;

    private String tipoUsuario;
    private String telefono;
    private String whatsapp;
    private Boolean verificadoEmail;
    private Boolean verificadoTelefono;

    // --- NUEVOS CAMPOS PARA RECUPERACIÓN DE CONTRASEÑA ---
    private String tokenPassword;
    private LocalDateTime fechaExpiracionToken;
    // -----------------------------------------------------

    @ManyToOne
    @JoinColumn(name = "tipo_documento_id")
    @JsonBackReference
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private TipoDocumento tipoDocumento;

    @Past(message = "Ingrese fecha válida")
    private LocalDate fechaExpedicion;

    @Past(message = "Ingrese fecha válida")
    private LocalDate fechaNacimiento;

    // --- Métodos de UserDetails (mantenemos estos porque son lógica de seguridad) ---

    @Override
    public String getUsername() { return email; }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + tipoUsuario));
    }

    @Override
    public boolean isAccountNonExpired() { return true; }
    @Override
    public boolean isAccountNonLocked() { return true; }
    @Override
    public boolean isCredentialsNonExpired() { return true; }
    @Override
    public boolean isEnabled() { return verificadoEmail != null && verificadoEmail; }
}