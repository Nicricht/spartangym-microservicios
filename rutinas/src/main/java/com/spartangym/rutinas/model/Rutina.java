package com.spartangym.rutinas.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "rutina")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Rutina {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "El nombre de la rutina es obligatorio")
    @Column(nullable = false)
    private String nombre;

    @NotBlank(message = "El objetivo es obligatorio")
    @Column(nullable = false)
    private String objetivo;

    @NotBlank(message = "El nivel es obligatorio")
    @Column(nullable = false)
    private String nivel;

    @NotNull(message = "El entrenador es obligatorio")
    @Column(nullable = false)
    private Integer entrenadorId;

    @Column(nullable = false)
    private String estado;
}