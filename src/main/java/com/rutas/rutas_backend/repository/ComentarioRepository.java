package com.rutas.rutas_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rutas.rutas_backend.model.Comentario;

public interface ComentarioRepository extends JpaRepository<Comentario, Integer> {}
