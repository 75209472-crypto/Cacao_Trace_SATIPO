package com.cacaotrace.application.service;

import com.cacaotrace.domain.model.Usuario;
import com.cacaotrace.domain.port.out.UsuarioRepositoryPort;

public class AutenticarUsuarioUseCase {

    private final UsuarioRepositoryPort usuarioRepository;

    public AutenticarUsuarioUseCase(UsuarioRepositoryPort usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario autenticar(String username, String password) {
        if (username == null || username.isBlank() || password == null || password.isBlank()) {
            throw new IllegalArgumentException("Debe ingresar usuario y contraseña.");
        }

        Usuario usuario = usuarioRepository.buscarPorUsername(username.trim())
                .orElseThrow(() -> new IllegalArgumentException("Usuario o contraseña incorrectos."));

        if (!usuario.isActivo()) {
            throw new IllegalArgumentException("El usuario se encuentra inactivo.");
        }

        if (!usuario.getPassword().equals(password)) {
            throw new IllegalArgumentException("Usuario o contraseña incorrectos.");
        }

        // Por seguridad nunca devolvemos la contraseña hacia la interfaz
        usuario.setPassword(null);
        return usuario;
    }
}