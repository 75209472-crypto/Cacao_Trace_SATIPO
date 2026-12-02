package com.cacaotrace.domain.port.out;

import com.cacaotrace.domain.model.Finca;
import java.util.List;
import java.util.Optional;

public interface FincaRepositoryPort {
    List<Finca> findAll();
    Optional<Finca> findById(Long id);
    Finca save(Finca finca);
    Finca update(Long id, Finca finca);
    void deleteById(Long id);
}