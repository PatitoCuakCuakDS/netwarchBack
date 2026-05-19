package com.example.netwatch_backend.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "intentos")
public class Intento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "reto_id", nullable = false)
    private Reto reto;

    @Column(name = "solucion_usuario", columnDefinition = "TEXT")
    private String solucionUsuario;

    @Column(nullable = false)
    private boolean valido = false;

    @Column(length = 10)
    private String fecha;
}