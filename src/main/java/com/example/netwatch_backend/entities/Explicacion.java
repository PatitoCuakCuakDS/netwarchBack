package com.example.netwatch_backend.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "explicaciones")
public class Explicacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 100)
    private String titulo;

    @Column(columnDefinition = "TEXT")
    private String definicion;

    @Column(name = "como_funciona", columnDefinition = "TEXT")
    private String comoFunciona;

    @Column(name = "como_prevenirlo", columnDefinition = "TEXT")
    private String comoPrevenirlo;
}