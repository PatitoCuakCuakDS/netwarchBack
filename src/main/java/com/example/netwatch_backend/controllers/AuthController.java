package com.example.netwatch_backend.controllers;

import com.example.netwatch_backend.dto.UsuarioDTO;
import com.example.netwatch_backend.entities.Usuario;
import com.example.netwatch_backend.services.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, String> body) {
        try {
            String nombre = body.get("nombre");
            String email = body.get("email");
            String contrasena = body.get("contrasena");

            Usuario usuario = authService.registrar(nombre, email, contrasena);

            Map<String, Object> response = new HashMap<>();
            response.put("usuario", UsuarioDTO.fromUsuario(usuario));
            response.put("mensaje", "Usuario registrado correctamente.");

            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        try {
            String email = body.get("email");
            String contrasena = body.get("contrasena");

            Optional<Usuario> usuario = authService.login(email, contrasena);

            if (usuario.isPresent()) {
                Map<String, Object> response = new HashMap<>();
                response.put("token", "TOKEN_TEMPORAL_" + usuario.get().getId());
                response.put("usuario", UsuarioDTO.fromUsuario(usuario.get()));
                return ResponseEntity.ok(response);
            } else {
                Map<String, String> error = new HashMap<>();
                error.put("error", "Email o contraseña incorrectos.");
                return ResponseEntity.badRequest().body(error);
            }

        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
}