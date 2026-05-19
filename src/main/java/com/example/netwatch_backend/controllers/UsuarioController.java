package com.example.netwatch_backend.controllers;

import com.example.netwatch_backend.dto.UsuarioDTO;
import com.example.netwatch_backend.entities.Usuario;
import com.example.netwatch_backend.services.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping
    public ResponseEntity<List<Usuario>> obtenerTodos() {
        return ResponseEntity.ok(usuarioService.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable int id) {
        Optional<Usuario> usuario = usuarioService.obtenerPorId(id);
        if (usuario.isPresent()) {
            return ResponseEntity.ok(usuario.get());
        } else {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Usuario no encontrado.");
            return ResponseEntity.badRequest().body(error);
        }
    }

    @GetMapping("/total")
    public ResponseEntity<?> obtenerTotal() {
        Map<String, Integer> response = new HashMap<>();
        response.put("total", usuarioService.obtenerTotal());
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable int id, @RequestBody Map<String, String> body) {
        Optional<Usuario> usuarioExistente = usuarioService.obtenerPorId(id);
        if (usuarioExistente.isEmpty()) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Usuario no encontrado.");
            return ResponseEntity.badRequest().body(error);
        }

        Usuario usuario = usuarioExistente.get();
        if (body.containsKey("nombre")) usuario.setNombre(body.get("nombre"));
        if (body.containsKey("email")) usuario.setEmail(body.get("email"));
        if (body.containsKey("rol")) usuario.setRol(Usuario.Rol.valueOf(body.get("rol")));
        if (body.containsKey("puntos")) usuario.setPuntos(Integer.parseInt(body.get("puntos")));
        if (body.containsKey("nivel")) usuario.setNivel(Integer.parseInt(body.get("nivel")));

        return ResponseEntity.ok(UsuarioDTO.fromUsuario(usuarioService.guardar(usuario)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable int id) {
        usuarioService.eliminar(id);
        Map<String, String> response = new HashMap<>();
        response.put("mensaje", "Usuario eliminado correctamente.");
        return ResponseEntity.ok(response);
    }
}