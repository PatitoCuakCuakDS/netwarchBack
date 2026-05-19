package com.example.netwatch_backend.repositories;

import com.example.netwatch_backend.entities.Progreso;
import com.example.netwatch_backend.entities.Usuario;
import com.example.netwatch_backend.entities.Reto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProgresoRepository extends JpaRepository<Progreso, Integer> {

    List<Progreso> findByUsuario(Usuario usuario);
    List<Progreso> findByUsuarioAndCompletadoTrue(Usuario usuario);
    Optional<Progreso> findByUsuarioAndReto(Usuario usuario, Reto reto);
    int countByUsuarioAndCompletadoTrue(Usuario usuario);
}