package com.rutas.rutas_backend.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.rutas.rutas_backend.model.Usuario;

@Repository
// JpaRepository<[Entidad], [Tipo de la clave primaria]>
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
  // Método personalizado para buscar un usuario por su nombre de usuario.
  // Spring Data JPA lo implementa automáticamente por el nombre del método.
  Optional<Usuario> findByUsername(String username);
}
