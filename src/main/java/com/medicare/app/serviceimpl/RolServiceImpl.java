package com.medicare.app.serviceimpl;

import com.medicare.app.domain.Rol;
import com.medicare.app.repository.RolRepository;
import com.medicare.app.service.RolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RolServiceImpl implements RolService {

    @Autowired
    private RolRepository rolRepo;

    @Override
    public List<Rol> listarTodos() {
        return rolRepo.findAll();
    }

    @Override
    public Rol guardar(Rol rol) {
        return rolRepo.save(rol);
    }

    @Override
    public Rol obtenerPorId(Long id) {
        return rolRepo.findById(id).orElse(null);
    }

    @Override
    public void eliminarPorId(Long id) {
        rolRepo.deleteById(id);
    }
}
