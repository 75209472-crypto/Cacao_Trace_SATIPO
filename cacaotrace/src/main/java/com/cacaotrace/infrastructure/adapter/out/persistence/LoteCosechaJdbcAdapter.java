package com.cacaotrace.infrastructure.adapter.out.persistence;

import com.cacaotrace.domain.model.LoteCosecha;
import com.cacaotrace.domain.port.out.LoteCosechaRepositoryPort;
import java.sql.Date;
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
public class LoteCosechaJdbcAdapter implements LoteCosechaRepositoryPort {

    private final JdbcTemplate jdbcTemplate;

    public LoteCosechaJdbcAdapter(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<LoteCosecha> loteRowMapper = (rs, rowNum) -> LoteCosecha.builder()
            .id(rs.getLong("id"))
            .codigoLote(rs.getString("codigo_lote"))
            .fincaId(rs.getLong("finca_id"))
            .nombreFinca(rs.getString("nombre_finca"))
            .variedadCacao(rs.getString("variedad_cacao"))
            .fechaCosecha(rs.getDate("fecha_cosecha").toLocalDate())
            .pesoBabaKg(rs.getDouble("peso_baba_kg"))
            .pesoSecoKg(rs.getDouble("peso_seco_kg"))
            .humedadPorcentaje(rs.getDouble("humedad_porcentaje"))
            .estadoProceso(rs.getString("estado_proceso"))
            .build();

    @Override
    public List<LoteCosecha> findAll() {
        String sql = """
            SELECT l.id, l.codigo_lote, l.finca_id, f.nombre AS nombre_finca,
                   l.variedad_cacao, l.fecha_cosecha, l.peso_baba_kg,
                   l.peso_seco_kg, l.humedad_porcentaje, l.estado_proceso
            FROM lotes_cosecha l
            INNER JOIN fincas f ON l.finca_id = f.id
            ORDER BY l.id DESC
            """;
        return jdbcTemplate.query(sql, loteRowMapper);
    }

    @Override
    public Optional<LoteCosecha> findById(Long id) {
        String sql = """
            SELECT l.id, l.codigo_lote, l.finca_id, f.nombre AS nombre_finca,
                   l.variedad_cacao, l.fecha_cosecha, l.peso_baba_kg,
                   l.peso_seco_kg, l.humedad_porcentaje, l.estado_proceso
            FROM lotes_cosecha l
            INNER JOIN fincas f ON l.finca_id = f.id
            WHERE l.id = ?
            """;
        List<LoteCosecha> resultados = jdbcTemplate.query(sql, loteRowMapper, id);
        return resultados.stream().findFirst();
    }

    @Override
    public LoteCosecha save(LoteCosecha lote) {
        String sql = "INSERT INTO lotes_cosecha (codigo_lote, finca_id, variedad_cacao, fecha_cosecha, peso_baba_kg, peso_seco_kg, humedad_porcentaje, estado_proceso) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, lote.getCodigoLote());
            ps.setLong(2, lote.getFincaId());
            ps.setString(3, lote.getVariedadCacao());
            ps.setDate(4, Date.valueOf(lote.getFechaCosecha()));
            ps.setDouble(5, lote.getPesoBabaKg());
            ps.setDouble(6, lote.getPesoSecoKg());
            ps.setDouble(7, lote.getHumedadPorcentaje());
            ps.setString(8, lote.getEstadoProceso());
            return ps;
        }, keyHolder);

        Long nuevoId = keyHolder.getKey() != null ? keyHolder.getKey().longValue() : null;
        return findById(nuevoId).orElse(lote);
    }

    @Override
    public LoteCosecha update(Long id, LoteCosecha lote) {
        String sql = "UPDATE lotes_cosecha SET finca_id = ?, variedad_cacao = ?, fecha_cosecha = ?, peso_baba_kg = ?, peso_seco_kg = ?, humedad_porcentaje = ?, estado_proceso = ? WHERE id = ?";
        jdbcTemplate.update(sql,
                lote.getFincaId(),
                lote.getVariedadCacao(),
                Date.valueOf(lote.getFechaCosecha()),
                lote.getPesoBabaKg(),
                lote.getPesoSecoKg(),
                lote.getHumedadPorcentaje(),
                lote.getEstadoProceso(),
                id);
        return findById(id).orElseThrow();
    }

    @Override
    public void deleteById(Long id) {
        jdbcTemplate.update("DELETE FROM lotes_cosecha WHERE id = ?", id);
    }
}