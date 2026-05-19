package com.example.netwatch_backend.repositories;

import com.example.netwatch_backend.entities.Explicacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExplicacionRepository extends JpaRepository<Explicacion, Integer> {

    List<Explicacion> findByTituloContainingIgnoreCase(String titulo);
}