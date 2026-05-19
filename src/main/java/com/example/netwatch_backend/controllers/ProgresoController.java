package com.example.netwatch_backend.controllers;

import com.example.netwatch_backend.entities.Progreso;
import com.example.netwatch_backend.entities.Reto;
import com.example.netwatch_backend.entities.Usuario;
import com.example.netwatch_backend.repositories.ProgresoRepository;
import com.example.netwatch_backend.repositories.RetoRepository;
import com.example.netwatch_backend.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/progreso")
@CrossOrigin(origins = "*")
public class ProgresoController {

    @Autowired
    private ProgresoRepository progresoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private RetoRepository retoRepository;

    @PostMapping("/completar")
    public ResponseEntity<?> completarReto(@RequestBody Map<String, Integer> body) {
        int usuarioId = body.get("usuarioId");
        int retoId = body.get("retoId");

        Optional<Usuario> usuario = usuarioRepository.findById(usuarioId);
        Optional<Reto> reto = retoRepository.findById(retoId);

        if (usuario.isEmpty() || reto.isEmpty()) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Usuario o reto no encontrado.");
            return ResponseEntity.badRequest().body(error);
        }

        // Comprobar si ya está completado
        Optional<Progreso> progresoExistente = progresoRepository.findByUsuarioAndReto(usuario.get(), reto.get());
        if (progresoExistente.isPresent() && progresoExistente.get().isCompletado()) {
            Map<String, String> response = new HashMap<>();
            response.put("mensaje", "Reto ya completado anteriormente.");
            return ResponseEntity.ok(response);
        }

        // Guardar progreso
        Progreso progreso = progresoExistente.orElse(new Progreso());
        progreso.setUsuario(usuario.get());
        progreso.setReto(reto.get());
        progreso.setCompletado(true);
        progreso.setFechaCompletado(LocalDate.now().toString());
        progresoRepository.save(progreso);

        // Sumar puntos al usuario
        Usuario u = usuario.get();
        u.setPuntos(u.getPuntos() + 100);
        u.setNivel((u.getPuntos() / 200) + 1);
        usuarioRepository.save(u);

        Map<String, Object> response = new HashMap<>();
        response.put("mensaje", "Reto completado correctamente.");
        response.put("puntos", u.getPuntos());
        response.put("nivel", u.getNivel());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<?> obtenerProgresoUsuario(@PathVariable int usuarioId) {
        Optional<Usuario> usuario = usuarioRepository.findById(usuarioId);
        if (usuario.isEmpty()) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Usuario no encontrado.");
            return ResponseEntity.badRequest().body(error);
        }

        List<Progreso> progresos = progresoRepository.findByUsuarioAndCompletadoTrue(usuario.get());
        return ResponseEntity.ok(progresos);
    }
}
