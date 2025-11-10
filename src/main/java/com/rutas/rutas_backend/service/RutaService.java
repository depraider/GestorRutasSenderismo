package com.rutas.rutas_backend.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.rutas.rutas_backend.model.Ruta;
import com.rutas.rutas_backend.repository.RutaRepository;

@Service // Indica que esta clase es un bean de Servicio de Spring
public class RutaService {
  // 1. Inyección de Dependencias
  // Sptring inyectará automáticamente una instancia de RutaRepository
  private final RutaRepository rutaRepository;

  @Autowired
  public RutaService(RutaRepository rutaRepository) {
    this.rutaRepository = rutaRepository;
  }

  // 2 Metodo para obtener todas las rutas
  public List<Ruta> findAll() {
    // Usa el método que heredamos de JpaRepository
    return rutaRepository.findAll();
  }

  // 3. Método para crear una nueva ruta
  public Ruta save(Ruta ruta) {
    // Lógica de negocio antes de guardar:
    // Por ejemplo, asignar la fecha de creación si no viene
    if (ruta.getFechaCreacion() == null) {
      ruta.setFechaCreacion(LocalDate.now());
    }

    // Guardar en la DB
    return rutaRepository.save(ruta);
  }

  // 4. Método para buscar una ruta por su ID
  public Optional<Ruta> findById(Long id) {
    return rutaRepository.findById(id);
  }

  // 5. Método para borrar una ruta
  public void deleteById(Long id) {
    rutaRepository.deleteById(id);
  }
}
