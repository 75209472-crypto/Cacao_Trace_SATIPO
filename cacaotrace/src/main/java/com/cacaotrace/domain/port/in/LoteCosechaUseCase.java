package com.cacaotrace.domain.port.in;

import com.cacaotrace.domain.model.LoteCosecha;
import java.util.List;
import java.util.Optional;

public interface LoteCosechaUseCase {
    List<LoteCosecha> listarTodos();
    Optional<LoteCosecha> obtenerPorId(Long id);
    LoteCosecha registrarLote(LoteCosecha lote);
    LoteCosecha actualizarLote(Long id, LoteCosecha lote);
    void eliminarLote(Long id);
}