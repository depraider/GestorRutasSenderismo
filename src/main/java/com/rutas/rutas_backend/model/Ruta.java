package com.rutas.rutas_backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Table(name = "ruta")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Ruta {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private long id;

  @ManyToOne // Relación de muchos a uno: muchas rutas pueden ser creadas por un usuario
  @JoinColumn(name = "creador_id", nullable = false) // Columna FK en la tabla ruta
  @JsonIgnoreProperties("rutasCreadas")
  private Usuario creador;

  @OneToMany(mappedBy = "ruta", cascade = CascadeType.ALL, orphanRemoval = true)
  @JsonManagedReference
  private List<PuntoInteres> puntosInteres;

  @OneToMany(mappedBy = "ruta", cascade = CascadeType.ALL, orphanRemoval = true)
  @JsonManagedReference
  private List<Comentario> comentarios;

  @Column(nullable = false, length = 150)
  private String nombre;

  @Lob // Para textos largos
  @Column(nullable = false)
  private String descripcion;

  @Column(nullable = false, length = 20)
  private String dificultad;

  @Column(name = "distancia_km", nullable = false, precision = 5, scale = 2)
  private BigDecimal distanciaKm; // Usar BigDecimal para precisión monetaría/decimal

  @Column(name = "duracion_horas", nullable = false, precision = 4, scale = 2)
  private BigDecimal duracionHoras;

  @Column(name = "fecha_creacion", nullable = false)
  private LocalDate fechaCreacion;
}
