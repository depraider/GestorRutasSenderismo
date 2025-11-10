package com.rutas.rutas_backend.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "usuario")
@Data // Genera getters, setters, toString, equals y hashCode (de Lombok)
@NoArgsConstructor // Genera constructor sin argumentos (de Lombok)
@AllArgsConstructor // Genera constructor con todos loso argumentos (de Lombok)
public class Usuario {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private long id;

  @OneToMany(mappedBy = "creador", cascade = CascadeType.ALL)
  private List<Ruta> rutasCreadas;

  @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL)
  private List<Comentario> comentariosRealizados;

  @Column(unique = true, nullable = false, length = 50)
  private String username;

  @Column(unique = true, nullable = false, length = 100)
  private String email;

  @Column(nullable = false)
  @JsonIgnore
  private String password; // Se guardara hasheada

  @Column(nullable = false, length = 100)
  private String nombre;

  // Asignaremos roles como ROLE_USER, ROLE_ADMIN, etc.
  @Column(nullable = false, length = 20)
  private String rol;
}
