package com.example.netwatch_backend.controllers;

import com.example.netwatch_backend.entities.Intento;
import com.example.netwatch_backend.entities.Reto;
import com.example.netwatch_backend.entities.Usuario;
import com.example.netwatch_backend.repositories.IntentoRepository;
import com.example.netwatch_backend.repositories.UsuarioRepository;
import com.example.netwatch_backend.services.RetoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/retos")
@CrossOrigin(origins = "*")
public class RetoController {

    @Autowired
    private RetoService retoService;

    @Autowired
    private IntentoRepository intentoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping
    public ResponseEntity<List<Reto>> obtenerTodos() {
        return ResponseEntity.ok(retoService.obtenerActivos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable int id) {
        Optional<Reto> reto = retoService.obtenerPorId(id);
        if (reto.isPresent()) {
            return ResponseEntity.ok(reto.get());
        } else {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Reto no encontrado.");
            return ResponseEntity.badRequest().body(error);
        }
    }

    @PostMapping
    public ResponseEntity<Reto> crear(@RequestBody Reto reto) {
        return ResponseEntity.ok(retoService.guardar(reto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Reto> actualizar(@PathVariable int id, @RequestBody Reto reto) {
        return ResponseEntity.ok(retoService.actualizar(id, reto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable int id) {
        retoService.eliminar(id);
        Map<String, String> response = new HashMap<>();
        response.put("mensaje", "Reto eliminado correctamente.");
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{id}/validar")
    public ResponseEntity<?> validar(@PathVariable int id, @RequestBody Map<String, String> body) {
        Optional<Reto> reto = retoService.obtenerPorId(id);
        if (reto.isEmpty()) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Reto no encontrado.");
            return ResponseEntity.badRequest().body(error);
        }

        String payload = body.get("payload");
        String solucion = reto.get().getSolucion();
        boolean valido = payload != null && solucion != null && payload.contains(solucion);

        if (body.containsKey("usuarioId")) {
            try {
                int usuarioId = Integer.parseInt(body.get("usuarioId"));
                Optional<Usuario> usuario = usuarioRepository.findById(usuarioId);
                if (usuario.isPresent()) {
                    Intento intento = new Intento();
                    intento.setUsuario(usuario.get());
                    intento.setReto(reto.get());
                    intento.setSolucionUsuario(payload);
                    intento.setValido(valido);
                    intento.setFecha(LocalDate.now().toString());
                    intentoRepository.save(intento);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        Map<String, Object> response = new HashMap<>();
        response.put("valido", valido);
        response.put("mensaje", valido ? "¡Reto superado!" : "Payload incorrecto. Sigue intentándolo.");
        return ResponseEntity.ok(response);
    }
}