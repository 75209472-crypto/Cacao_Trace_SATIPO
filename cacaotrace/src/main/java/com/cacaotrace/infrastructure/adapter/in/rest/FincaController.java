package com.cacaotrace.infrastructure.adapter.in.rest;

import com.cacaotrace.domain.model.Finca;
import com.cacaotrace.domain.port.in.FincaUseCase;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/fincas")
@CrossOrigin(origins = "*")
public class FincaController {

    private final FincaUseCase fincaUseCase;

    public FincaController(FincaUseCase fincaUseCase) {
        this.fincaUseCase = fincaUseCase;
    }

    @GetMapping
    public ResponseEntity<List<Finca>> listar() {
        return ResponseEntity.ok(fincaUseCase.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Finca> obtener(@PathVariable Long id) {
        return fincaUseCase.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Map<String, Object> body) {
        try {
            Finca finca = mapearFinca(body);
            return ResponseEntity.status(HttpStatus.CREATED).body(fincaUseCase.registrarFinca(finca));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody Map<String, Object> body) {
        try {
            Finca finca = mapearFinca(body);
            return ResponseEntity.ok(fincaUseCase.actualizarFinca(id, finca));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        try {
            fincaUseCase.eliminarFinca(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    private Finca mapearFinca(Map<String, Object> body) {
        return Finca.builder()
                .codigoFinca((String) body.get("codigoFinca"))
                .nombre((String) body.get("nombre"))
                .productor((String) body.get("productor"))
                .distrito((String) body.get("distrito"))
                .hectareas(body.get("hectareas") != null ? Double.valueOf(body.get("hectareas").toString()) : null)
                .certificacion((String) body.get("certificacion"))
                .activa(body.get("activa") == null || Boolean.parseBoolean(body.get("activa").toString()))
                .build();
    }
}