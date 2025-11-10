package com.rutas.rutas_backend.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "comentario")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Comentario {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private int id;

  @ManyToOne
  @JoinColumn(name = "usuario_id", nullable = false)
  @JsonIgnoreProperties({"rutasCreadas", "comentariosRealizados"})
  private Usuario usuario;

  @ManyToOne
  @JoinColumn(name = "ruta_id", nullable = false)
  @JsonBackReference
  private Ruta ruta;

  @Lob
  @Column(nullable = false)
  private String texto;

  @Column
  private Integer valoracion;

  @Column(nullable = false)
  private LocalDateTime fecha;
}
