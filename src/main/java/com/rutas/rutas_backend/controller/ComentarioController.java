package com.rutas.rutas_backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rutas.rutas_backend.model.Comentario;
import com.rutas.rutas_backend.service.ComentarioService;

@RestController
@RequestMapping("/api/comentarios")
public class ComentarioController {
  @Autowired
  private ComentarioService comentarioService;

  @GetMapping
  public ResponseEntity<List<Comentario>> getAllComentarios() {
    List<Comentario> comentarios = comentarioService.findAll();
    return ResponseEntity.ok(comentarios);
  }

  @PostMapping
  public ResponseEntity<Comentario> crearComentario(@RequestBody Comentario comentario) {
    Comentario nuevoComentario = comentarioService.guardarComentario(comentario);
    return new ResponseEntity<>(nuevoComentario, HttpStatus.CREATED);
  }
}
