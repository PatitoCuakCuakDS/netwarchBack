package com.example.netwatch_backend.repositories;

import com.example.netwatch_backend.entities.Intento;
import com.example.netwatch_backend.entities.Usuario;
import com.example.netwatch_backend.entities.Reto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IntentoRepository extends JpaRepository<Intento, Integer> {

    List<Intento> findByUsuario(Usuario usuario);
    List<Intento> findByUsuarioAndReto(Usuario usuario, Reto reto);
    List<Intento> findByUsuarioAndValidoTrue(Usuario usuario);
    int countByUsuario(Usuario usuario);
}