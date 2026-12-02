package com.cacaotrace.domain.port.out;

import com.cacaotrace.domain.model.LoteCosecha;
import java.util.List;
import java.util.Optional;

public interface LoteCosechaRepositoryPort {
    List<LoteCosecha> findAll();
    Optional<LoteCosecha> findById(Long id);
    LoteCosecha save(LoteCosecha lote);
    LoteCosecha update(Long id, LoteCosecha lote);
    void deleteById(Long id);
}