package com.cacaotrace.application.service;

import com.cacaotrace.domain.model.Finca;
import com.cacaotrace.domain.port.in.FincaUseCase;
import com.cacaotrace.domain.port.out.FincaRepositoryPort;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class FincaService implements FincaUseCase {

    private final FincaRepositoryPort fincaRepositoryPort;

    public FincaService(FincaRepositoryPort fincaRepositoryPort) {
        this.fincaRepositoryPort = fincaRepositoryPort;
    }

    @Override
    public List<Finca> listarTodas() {
        return fincaRepositoryPort.findAll();
    }

    @Override
    public Optional<Finca> obtenerPorId(Long id) {
        return fincaRepositoryPort.findById(id);
    }

    @Override
    public Finca registrarFinca(Finca finca) {
        String codigoGenerado = (finca.getCodigoFinca() == null || finca.getCodigoFinca().isBlank())
                ? "FNC-SAT-" + UUID.randomUUID().toString().substring(0, 5).toUpperCase()
                : finca.getCodigoFinca();

        Finca nuevaFinca = Finca.builder()
                .codigoFinca(codigoGenerado)
                .nombre(finca.getNombre())
                .productor(finca.getProductor())
                .distrito(finca.getDistrito())
                .hectareas(finca.getHectareas())
                .certificacion(finca.getCertificacion())
                .activa(finca.isActiva())
                .build();

        return fincaRepositoryPort.save(nuevaFinca);
    }

    @Override
    public Finca actualizarFinca(Long id, Finca finca) {
        if (fincaRepositoryPort.findById(id).isEmpty()) {
            throw new IllegalArgumentException("No existe la finca con ID: " + id);
        }
        return fincaRepositoryPort.update(id, finca);
    }

    @Override
    public void eliminarFinca(Long id) {
        if (fincaRepositoryPort.findById(id).isEmpty()) {
            throw new IllegalArgumentException("No existe la finca con ID: " + id);
        }
        fincaRepositoryPort.deleteById(id);
    }
}