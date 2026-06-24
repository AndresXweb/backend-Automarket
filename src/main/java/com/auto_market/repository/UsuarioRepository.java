package com.auto_market.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.auto_market.entity.Usuario;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByEmail(String email);

    boolean existsByEmail(String email);

    // --- NUEVO MÉTODO PARA RECUPERACIÓN DE CONTRASEÑA ---
    Optional<Usuario> findByTokenPassword(String tokenPassword);
}