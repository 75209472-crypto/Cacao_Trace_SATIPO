package com.cacaotrace.infrastructure.adapter.out.persistence;

import com.cacaotrace.domain.model.Finca;
import com.cacaotrace.domain.port.out.FincaRepositoryPort;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

@Repository
public class FincaJdbcAdapter implements FincaRepositoryPort {

    private final JdbcTemplate jdbcTemplate;

    public FincaJdbcAdapter(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Finca> fincaRowMapper = (rs, rowNum) -> Finca.builder()
            .id(rs.getLong("id"))
            .codigoFinca(rs.getString("codigo_finca"))
            .nombre(rs.getString("nombre"))
            .productor(rs.getString("productor"))
            .distrito(rs.getString("distrito"))
            .hectareas(rs.getDouble("hectareas"))
            .certificacion(rs.getString("certificacion"))
            .activa(rs.getBoolean("activa"))
            .build();

    @Override
    public List<Finca> findAll() {
        String sql = "SELECT id, codigo_finca, nombre, productor, distrito, hectareas, certificacion, activa FROM fincas ORDER BY id DESC";
        return jdbcTemplate.query(sql, fincaRowMapper);
    }

    @Override
    public Optional<Finca> findById(Long id) {
        String sql = "SELECT id, codigo_finca, nombre, productor, distrito, hectareas, certificacion, activa FROM fincas WHERE id = ?";
        List<Finca> resultados = jdbcTemplate.query(sql, fincaRowMapper, id);
        return resultados.stream().findFirst();
    }

    @Override
    public Finca save(Finca finca) {
        String sql = "INSERT INTO fincas (codigo_finca, nombre, productor, distrito, hectareas, certificacion, activa) VALUES (?, ?, ?, ?, ?, ?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, finca.getCodigoFinca());
            ps.setString(2, finca.getNombre());
            ps.setString(3, finca.getProductor());
            ps.setString(4, finca.getDistrito());
            ps.setDouble(5, finca.getHectareas());
            ps.setString(6, finca.getCertificacion());
            ps.setBoolean(7, finca.isActiva());
            return ps;
        }, keyHolder);

        Long nuevoId = keyHolder.getKey() != null ? keyHolder.getKey().longValue() : null;
        return findById(nuevoId).orElse(finca);
    }

    @Override
    public Finca update(Long id, Finca finca) {
        String sql = "UPDATE fincas SET nombre = ?, productor = ?, distrito = ?, hectareas = ?, certificacion = ?, activa = ? WHERE id = ?";
        jdbcTemplate.update(sql,
                finca.getNombre(),
                finca.getProductor(),
                finca.getDistrito(),
                finca.getHectareas(),
                finca.getCertificacion(),
                finca.isActiva(),
                id);
        return findById(id).orElseThrow();
    }

    @Override
    public void deleteById(Long id) {
        jdbcTemplate.update("DELETE FROM fincas WHERE id = ?", id);
    }
}