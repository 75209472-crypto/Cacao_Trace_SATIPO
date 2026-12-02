package com.cacaotrace.application.service;

import com.cacaotrace.domain.model.LoteCosecha;
import com.cacaotrace.domain.port.in.LoteCosechaUseCase;
import com.cacaotrace.domain.port.out.FincaRepositoryPort;
import com.cacaotrace.domain.port.out.LoteCosechaRepositoryPort;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class LoteCosechaService implements LoteCosechaUseCase {

    private final LoteCosechaRepositoryPort loteRepositoryPort;
    private final FincaRepositoryPort fincaRepositoryPort;

    public LoteCosechaService(LoteCosechaRepositoryPort loteRepositoryPort, FincaRepositoryPort fincaRepositoryPort) {
        this.loteRepositoryPort = loteRepositoryPort;
        this.fincaRepositoryPort = fincaRepositoryPort;
    }

    @Override
    public List<LoteCosecha> listarTodos() {
        return loteRepositoryPort.findAll();
    }

    @Override
    public Optional<LoteCosecha> obtenerPorId(Long id) {
        return loteRepositoryPort.findById(id);
    }

    @Override
    public LoteCosecha registrarLote(LoteCosecha lote) {
        if (fincaRepositoryPort.findById(lote.getFincaId()).isEmpty()) {
            throw new IllegalArgumentException("La finca seleccionada no existe.");
        }

        String codigoGenerado = (lote.getCodigoLote() == null || lote.getCodigoLote().isBlank())
                ? "LOT-2026-" + UUID.randomUUID().toString().substring(0, 4).toUpperCase()
                : lote.getCodigoLote();

        LoteCosecha nuevoLote = LoteCosecha.builder()
                .codigoLote(codigoGenerado)
                .fincaId(lote.getFincaId())
                .variedadCacao(lote.getVariedadCacao())
                .fechaCosecha(lote.getFechaCosecha() != null ? lote.getFechaCosecha() : LocalDate.now())
                .pesoBabaKg(lote.getPesoBabaKg())
                .pesoSecoKg(lote.getPesoSecoKg() != null ? lote.getPesoSecoKg() : 0.0)
                .humedadPorcentaje(lote.getHumedadPorcentaje() != null ? lote.getHumedadPorcentaje() : 7.5)
                .estadoProceso(lote.getEstadoProceso() != null ? lote.getEstadoProceso() : "FERMENTACION")
                .build();

        return loteRepositoryPort.save(nuevoLote);
    }

    @Override
    public LoteCosecha actualizarLote(Long id, LoteCosecha lote) {
        if (loteRepositoryPort.findById(id).isEmpty()) {
            throw new IllegalArgumentException("No existe el lote con ID: " + id);
        }
        return loteRepositoryPort.update(id, lote);
    }

    @Override
    public void eliminarLote(Long id) {
        if (loteRepositoryPort.findById(id).isEmpty()) {
            throw new IllegalArgumentException("No existe el lote con ID: " + id);
        }
        loteRepositoryPort.deleteById(id);
    }
}