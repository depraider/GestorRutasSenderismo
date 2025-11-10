package com.rutas.rutas_backend.model;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "puntoInteres")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PuntoInteres {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private int id;

  @ManyToOne
  @JoinColumn(name = "ruta_id", nullable = false)
  @JsonBackReference
  private Ruta ruta;

  @Column(nullable = false, length = 100)
  private String nombre;

  @Lob
  private String descripcion;

  @Column(nullable = false, precision = 10, scale = 8)
  private BigDecimal latitud;

  @Column(nullable = false, precision = 11, scale = 8)
  private BigDecimal longitud;
}
