package com.example.netwatch_backend.services;

import com.example.netwatch_backend.entities.Reto;
import com.example.netwatch_backend.repositories.RetoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RetoService {

    @Autowired
    private RetoRepository retoRepository;

    public List<Reto> obtenerTodos() {
        return retoRepository.findAll();
    }

    public List<Reto> obtenerActivos() {
        return retoRepository.findByActivoTrue();
    }

    public Optional<Reto> obtenerPorId(int id) {
        return retoRepository.findById(id);
    }

    public Reto guardar(Reto reto) {
        return retoRepository.save(reto);
    }

    public void eliminar(int id) {
        retoRepository.deleteById(id);
    }

    public int obtenerTotal() {
        return (int) retoRepository.count();
    }

    public Reto actualizar(int id, Reto retoActualizado) {
        retoActualizado.setId(id);
        return retoRepository.save(retoActualizado);
    }
}