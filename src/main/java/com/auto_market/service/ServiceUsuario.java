package com.auto_market.service;

import com.auto_market.entity.Usuario;
import java.util.List;
import java.util.Optional;

public interface ServiceUsuario {
    List<Usuario> findAll();
    Optional<Usuario> findById(Long id);
    Usuario save(Usuario usuario);
    void deleteById(Long id);
}