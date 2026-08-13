package com.medicare.app.service;

import com.medicare.app.domain.Rol;
import java.util.List;

public interface RolService {

    List<Rol> listarTodos();

    Rol guardar(Rol rol);

    Rol obtenerPorId(Long id);

    void eliminarPorId(Long id);
}
