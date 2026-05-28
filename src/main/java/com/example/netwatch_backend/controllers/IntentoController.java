package com.example.netwatch_backend.controllers;

import com.example.netwatch_backend.repositories.IntentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/intentos")
@CrossOrigin(origins = "*")
public class IntentoController {

    @Autowired
    private IntentoRepository intentoRepository;

    @GetMapping("/total")
    public ResponseEntity<?> obtenerTotal() {
        Map<String, Long> response = new HashMap<>();
        response.put("total", intentoRepository.count());
        return ResponseEntity.ok(response);
    }
}