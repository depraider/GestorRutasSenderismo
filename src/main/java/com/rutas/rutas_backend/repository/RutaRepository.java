package com.rutas.rutas_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rutas.rutas_backend.model.Ruta;
import java.util.List;

@Repository
public interface RutaRepository extends JpaRepository<Ruta, Long> {
  // Buscar rutas por dificultad
  List<Ruta> findByDificultad(String dificultad);

  // Buscar todas las rutas creadas por un usuario específico (usando la FK)
  List<Ruta> findByCreadorId(Long creadorId);
}
