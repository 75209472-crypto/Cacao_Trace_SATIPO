package com.cacaotrace.domain.port.out;

import com.cacaotrace.domain.model.Usuario;
import java.util.Optional;

public interface UsuarioRepositoryPort {
    Optional<Usuario> buscarPorUsername(String username);
}