package com.auto_market.service.impl;

import com.auto_market.dto.AuthResponseDto;
import com.auto_market.dto.LoginDto;
import com.auto_market.dto.RegisterUsuarioDto;
import com.auto_market.dto.ForgotPasswordDto;
import com.auto_market.dto.ResetPasswordDto;
import com.auto_market.entity.TipoDocumento;
import com.auto_market.entity.Usuario;
import com.auto_market.repository.TipoDocumentoRepository;
import com.auto_market.repository.UsuarioRepository;
import com.auto_market.service.AuthService;
import com.auto_market.service.EmailService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class AuthServiceImpl implements AuthService {

    private final UsuarioRepository usuarioRepository;
    private final TipoDocumentoRepository tipoDocumentoRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;

    public AuthServiceImpl(UsuarioRepository usuarioRepository,
                           TipoDocumentoRepository tipoDocumentoRepository,
                           PasswordEncoder passwordEncoder,
                           EmailService emailService) {
        this.usuarioRepository = usuarioRepository;
        this.tipoDocumentoRepository = tipoDocumentoRepository;
        this.passwordEncoder = passwordEncoder;
        this.emailService = emailService;
    }

    @Override
    public String register(RegisterUsuarioDto dto) {
        if (usuarioRepository.existsByEmail(dto.getCorreo())) {
            throw new RuntimeException("El usuario ya existe");
        }

        TipoDocumento tipoDoc = tipoDocumentoRepository.findById(dto.getTipoDocumentoId())
                .orElseThrow(() -> new RuntimeException("Tipo de documento no encontrado"));

        String hashPassword = passwordEncoder.encode(dto.getPassword());

        Usuario usuario = new Usuario();
        usuario.setNombre(dto.getNombre());
        usuario.setEmail(dto.getCorreo());
        usuario.setPassword(hashPassword);
        usuario.setTelefono(dto.getTelefono());
        usuario.setWhatsapp(dto.getWhatsapp());
        usuario.setFechaNacimiento(dto.getFechaNacimiento());
        usuario.setFechaExpedicion(dto.getFechaExpedicion());
        usuario.setTipoDocumento(tipoDoc);

        usuario.setTipoUsuario("CLIENTE");
        usuario.setVerificadoEmail(true);
        usuario.setVerificadoTelefono(false);

        usuarioRepository.save(usuario);
        return "Usuario registrado con éxito";
    }

    @Override
    public AuthResponseDto login(LoginDto dto) {
        Usuario usuario = usuarioRepository.findByEmail(dto.getCorreo())
                .orElseThrow(() -> new RuntimeException("Correo o contraseña incorrectos"));

        if (!passwordEncoder.matches(dto.getPassword(), usuario.getPassword())) {
            throw new RuntimeException("Correo o contraseña incorrectos");
        }

        return new AuthResponseDto("token-temp", usuario.getNombre(), usuario.getTipoUsuario(), "Exito");
    }

    // =========================================================================
    // LÓGICA DE RECUPERACIÓN DE CONTRASEÑA (MODIFICADA PARA TOKEN MANUAL)
    // =========================================================================

    public void enviarCorreoRecuperacion(ForgotPasswordDto dto) {
        Usuario usuario = usuarioRepository.findByEmail(dto.getCorreo())
                .orElseThrow(() -> new RuntimeException("No existe un usuario con este correo"));

        String token = UUID.randomUUID().toString();
        LocalDateTime expiracion = LocalDateTime.now().plusMinutes(15);

        usuario.setTokenPassword(token);
        usuario.setFechaExpiracionToken(expiracion);
        usuarioRepository.save(usuario);

        String asunto = "Recuperación de Contraseña - AutoMarket";

        // MODIFICACIÓN: Ahora enviamos el código para copiar y pegar
        String mensaje = "Hola " + usuario.getNombre() + ",\n\n" +
                "Has solicitado restablecer tu contraseña.\n" +
                "Tu código de recuperación es: " + token + "\n\n" +
                "Por favor, copia este código y pégalo en el formulario de la aplicación.\n" +
                "Este código expira en 15 minutos.\n\n" +
                "Si no fuiste tú, ignora este correo. Tu cuenta está segura.";

        emailService.enviarCorreo(usuario.getEmail(), asunto, mensaje);
    }

    public void cambiarPassword(ResetPasswordDto dto) {
        Usuario usuario = usuarioRepository.findByTokenPassword(dto.getToken())
                .orElseThrow(() -> new RuntimeException("Token inválido o no encontrado"));

        if (usuario.getFechaExpiracionToken().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("El token ha expirado. Solicita uno nuevo.");
        }

        usuario.setPassword(passwordEncoder.encode(dto.getNuevoPassword()));
        usuario.setTokenPassword(null);
        usuario.setFechaExpiracionToken(null);

        usuarioRepository.save(usuario);
    }
}