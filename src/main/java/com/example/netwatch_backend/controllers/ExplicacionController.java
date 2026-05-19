package com.example.netwatch_backend.controllers;

import com.example.netwatch_backend.entities.Explicacion;
import com.example.netwatch_backend.repositories.ExplicacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/explicaciones")
@CrossOrigin(origins = "*")
public class ExplicacionController {

    @Autowired
    private ExplicacionRepository explicacionRepository;

    @GetMapping
    public ResponseEntity<List<Explicacion>> obtenerTodas() {
        return ResponseEntity.ok(explicacionRepository.findAll());
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Explicacion>> buscar(@RequestParam String titulo) {
        return ResponseEntity.ok(explicacionRepository.findByTituloContainingIgnoreCase(titulo));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable int id) {
        Optional<Explicacion> explicacion = explicacionRepository.findById(id);
        if (explicacion.isPresent()) {
            return ResponseEntity.ok(explicacion.get());
        }
        Map<String, String> error = new HashMap<>();
        error.put("error", "Explicación no encontrada.");
        return ResponseEntity.badRequest().body(error);
    }

    @PostMapping
    public ResponseEntity<Explicacion> crear(@RequestBody Explicacion explicacion) {
        return ResponseEntity.ok(explicacionRepository.save(explicacion));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable int id, @RequestBody Explicacion explicacion) {
        Optional<Explicacion> existente = explicacionRepository.findById(id);
        if (existente.isEmpty()) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Explicación no encontrada.");
            return ResponseEntity.badRequest().body(error);
        }
        explicacion.setId(id);
        return ResponseEntity.ok(explicacionRepository.save(explicacion));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable int id) {
        explicacionRepository.deleteById(id);
        Map<String, String> response = new HashMap<>();
        response.put("mensaje", "Explicación eliminada correctamente.");
        return ResponseEntity.ok(response);
    }
}