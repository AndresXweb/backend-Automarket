package com.auto_market.service.impl;

import com.auto_market.dto.AuthResponseDto;
import com.auto_market.dto.LoginDto;
import com.auto_market.dto.RegisterUsuarioDto;
import com.auto_market.entity.TipoDocumento;
import com.auto_market.entity.Usuario;
import com.auto_market.repository.TipoDocumentoRepository;
import com.auto_market.repository.UsuarioRepository;
import com.auto_market.service.AuthService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    private final UsuarioRepository usuarioRepository;
    private final TipoDocumentoRepository tipoDocumentoRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthServiceImpl(UsuarioRepository usuarioRepository,
                           TipoDocumentoRepository tipoDocumentoRepository,
                           PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.tipoDocumentoRepository = tipoDocumentoRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public String register(RegisterUsuarioDto dto) {
        // 1. Validar existencia
        if (usuarioRepository.existsByEmail(dto.getCorreo())) {
            throw new RuntimeException("El usuario ya existe");
        }

        // 2. Buscar la relación (TipoDocumento) para garantizar integridad
        TipoDocumento tipoDoc = tipoDocumentoRepository.findById(dto.getTipoDocumentoId())
                .orElseThrow(() -> new RuntimeException("Tipo de documento no encontrado"));

        // 3. Encriptar
        String hashPassword = passwordEncoder.encode(dto.getPassword());

        // 4. Mapeo completo (Entidad vs DTO)
        Usuario usuario = new Usuario();
        usuario.setNombre(dto.getNombre());
        usuario.setEmail(dto.getCorreo());
        usuario.setPassword(hashPassword);
        usuario.setTelefono(dto.getTelefono());
        usuario.setWhatsapp(dto.getWhatsapp());
        usuario.setFechaNacimiento(dto.getFechaNacimiento());
        usuario.setFechaExpedicion(dto.getFechaExpedicion());
        usuario.setTipoDocumento(tipoDoc); // Asignamos la entidad encontrada

        // 5. Valores de sistema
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
}