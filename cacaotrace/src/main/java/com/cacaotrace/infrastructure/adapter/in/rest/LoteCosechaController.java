package com.cacaotrace.infrastructure.adapter.in.rest;

import com.cacaotrace.domain.model.LoteCosecha;
import com.cacaotrace.domain.port.in.LoteCosechaUseCase;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/lotes")
@CrossOrigin(origins = "*")
public class LoteCosechaController {

    private final LoteCosechaUseCase loteUseCase;

    public LoteCosechaController(LoteCosechaUseCase loteUseCase) {
        this.loteUseCase = loteUseCase;
    }

    @GetMapping
    public ResponseEntity<List<LoteCosecha>> listar() {
        return ResponseEntity.ok(loteUseCase.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LoteCosecha> obtener(@PathVariable Long id) {
        return loteUseCase.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Map<String, Object> body) {
        try {
            LoteCosecha lote = mapearLote(body);
            return ResponseEntity.status(HttpStatus.CREATED).body(loteUseCase.registrarLote(lote));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody Map<String, Object> body) {
        try {
            LoteCosecha lote = mapearLote(body);
            return ResponseEntity.ok(loteUseCase.actualizarLote(id, lote));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        try {
            loteUseCase.eliminarLote(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    private LoteCosecha mapearLote(Map<String, Object> body) {
        return LoteCosecha.builder()
                .codigoLote((String) body.get("codigoLote"))
                .fincaId(body.get("fincaId") != null ? Long.valueOf(body.get("fincaId").toString()) : null)
                .variedadCacao((String) body.get("variedadCacao"))
                .fechaCosecha(body.get("fechaCosecha") != null && !body.get("fechaCosecha").toString().isBlank()
                        ? LocalDate.parse(body.get("fechaCosecha").toString())
                        : LocalDate.now())
                .pesoBabaKg(body.get("pesoBabaKg") != null ? Double.valueOf(body.get("pesoBabaKg").toString()) : null)
                .pesoSecoKg(body.get("pesoSecoKg") != null ? Double.valueOf(body.get("pesoSecoKg").toString()) : 0.0)
                .humedadPorcentaje(body.get("humedadPorcentaje") != null ? Double.valueOf(body.get("humedadPorcentaje").toString()) : 7.5)
                .estadoProceso((String) body.get("estadoProceso"))
                .build();
    }
}