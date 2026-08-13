package com.medicare.app.service;

import com.medicare.app.domain.Usuario;
import java.util.List;

public interface UsuarioService {
    List<Usuario> listarTodos();
    Usuario guardar(Usuario usuario);
    Usuario obtenerPorId(Long id);
    Usuario obtenerPorEmail(String email);
    void eliminarPorId(Long id);
    List<Usuario> listarPorRol(Long rolId);
}