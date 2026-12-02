package com.cacaotrace.infrastructure.adapter.out.persistence;

import com.cacaotrace.domain.model.Usuario;
import com.cacaotrace.domain.port.out.UsuarioRepositoryPort;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class SqlServerUsuarioAdapter implements UsuarioRepositoryPort {

    private final JdbcTemplate jdbcTemplate;

    public SqlServerUsuarioAdapter(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Usuario> rowMapper = (rs, rowNum) -> new Usuario(
            rs.getInt("id"),
            rs.getString("username"),
            rs.getString("password"),
            rs.getString("nombre_completo"),
            rs.getString("rol"),
            rs.getBoolean("activo")
    );

    @Override
    public Optional<Usuario> buscarPorUsername(String username) {
        String sql = "SELECT id, username, password, nombre_completo, rol, activo FROM usuarios WHERE username = ?";
        List<Usuario> lista = jdbcTemplate.query(sql, rowMapper, username);
        return lista.stream().findFirst();
    }
}