package com.rutas.rutas_backend.controller;

import com.rutas.rutas_backend.model.Ruta;
import com.rutas.rutas_backend.service.RutaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // Indica a Spring que esta clase maneja peticiones REST
@RequestMapping("/api/rutas") // Mapea todas las peticiones a esta URL base
public class RutaController {
  // 1. Inyección de Dependencias: Usa el Servicio, no el Repositorio
  // directamente.
  private final RutaService rutaService;

  public RutaController(RutaService rutaService) {
    this.rutaService = rutaService;
  }

  // ENPOINT 1: GET /api/rutas
  @GetMapping
  public ResponseEntity<List<Ruta>> getAllRutas() {
    List<Ruta> rutas = rutaService.findAll();
    // Retorna la lista de rutas con un estado HTTP 200 OK
    return ResponseEntity.ok(rutas);
  }

  // ENDPOINT 2: POST /api/rutas
  @PostMapping
  public ResponseEntity<Ruta> createRuta(@RequestBody Ruta ruta) {
    // La anotación @RequestBody mapea el JSON entrante a la clase Ruta
    Ruta nuevaRuta = rutaService.save(ruta);
    // Retorna la ruta creada con une stado HTTP 201 CREATED
    return new ResponseEntity<>(nuevaRuta, HttpStatus.CREATED);
  }
}
