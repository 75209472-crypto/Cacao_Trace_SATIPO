package com.cacaotrace.domain.port.in;

import com.cacaotrace.domain.model.Finca;
import java.util.List;
import java.util.Optional;

public interface FincaUseCase {
    List<Finca> listarTodas();
    Optional<Finca> obtenerPorId(Long id);
    Finca registrarFinca(Finca finca);
    Finca actualizarFinca(Long id, Finca finca);
    void eliminarFinca(Long id);
}