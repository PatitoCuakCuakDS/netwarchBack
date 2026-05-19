package com.example.netwatch_backend.repositories;

import com.example.netwatch_backend.entities.Reto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RetoRepository extends JpaRepository<Reto, Integer> {

    List<Reto> findByActivoTrue();
    List<Reto> findByTipo(Reto.Tipo tipo);
}