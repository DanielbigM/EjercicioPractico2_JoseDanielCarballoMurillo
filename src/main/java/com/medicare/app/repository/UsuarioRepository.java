package com.medicare.app.repository;

import com.medicare.app.domain.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByEmail(String email);

    // Consulta avanzada 1: Buscar usuarios por ID de rol[cite: 1]
    @Query("SELECT u FROM Usuario u WHERE u.rol.id = :rolId")
    List<Usuario> obtenerUsuariosPorRol(@Param("rolId") Long rolId);
}
