package com.iplacex.discografia.api;

import com.iplacex.discografia.domain.Disco;
import com.iplacex.discografia.repository.DiscoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class DiscoController {

    private final DiscoRepository repo;

    public DiscoController(DiscoRepository repo) {
        this.repo = repo;
    }

    // Crear
    @PostMapping("/disco")
    public ResponseEntity<?> crear(@RequestBody Disco d) {
        if (d.getTitulo() == null || d.getArtista() == null) {
            return ResponseEntity.badRequest().body(Map.of("message", "titulo y artista son obligatorios"));
        }
        Disco saved = repo.save(d);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // Listar
    @GetMapping("/discos")
    public List<Disco> listar() {
        return repo.findAll();
    }

    // Obtener por id
    @GetMapping("/disco/{id}")
    public ResponseEntity<Disco> obtener(@PathVariable String id) {
        return repo.findById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Actualizar (PUT con set explícito)
    @PutMapping("/disco/{id}")
    public ResponseEntity<?> actualizar(@PathVariable String id, @RequestBody Map<String, Object> updates) {
        return repo.findById(id).map(existing -> {
            if (updates.containsKey("titulo")) existing.setTitulo((String) updates.get("titulo"));
            if (updates.containsKey("artista")) existing.setArtista((String) updates.get("artista"));
            if (updates.containsKey("anio")) {
                Object v = updates.get("anio");
                if (v instanceof Number) existing.setAnio(((Number) v).intValue());
            }
            if (updates.containsKey("genero")) existing.setGenero((String) updates.get("genero"));
            Disco saved = repo.save(existing);
            return ResponseEntity.ok(saved);
        }).orElse(ResponseEntity.notFound().build());
    }

    // Eliminar
    @DeleteMapping("/disco/{id}")
    public ResponseEntity<?> eliminar(@PathVariable String id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.ok(Map.of("message", "Eliminado"));
    }
}
