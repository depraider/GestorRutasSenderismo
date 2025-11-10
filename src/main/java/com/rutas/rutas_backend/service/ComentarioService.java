package com.rutas.rutas_backend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rutas.rutas_backend.model.Comentario;
import com.rutas.rutas_backend.repository.ComentarioRepository;

@Service
public class ComentarioService {
  private final ComentarioRepository comentarioRepository;

  @Autowired
  public ComentarioService(ComentarioRepository comentarioRepository) {
    this.comentarioRepository = comentarioRepository;
  }

  public List<Comentario> findAll() {
    return comentarioRepository.findAll();
  }

  public Comentario guardarComentario(Comentario comentario) {

    comentario.setFecha(java.time.LocalDateTime.now());

    return comentarioRepository.save(comentario);
  }
}
