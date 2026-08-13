package com.medicare.app.serviceimpl;

import com.medicare.app.domain.Usuario;
import com.medicare.app.repository.UsuarioRepository;
import com.medicare.app.service.EmailService;
import com.medicare.app.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepo;

    @Autowired
    private EmailService emailService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public List<Usuario> listarTodos() {
        return usuarioRepo.findAll();
    }

    @Override
    public Usuario guardar(Usuario usuario) {
        boolean esNuevo = (usuario.getId() == null);

        if (esNuevo || (usuario.getPassword() != null && !usuario.getPassword().startsWith("$2a$"))) {
            usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        }

        Usuario guardado = usuarioRepo.save(usuario);

        if (esNuevo && guardado.getEmail() != null) {
            emailService.enviarCorreoBienvenida(guardado.getEmail(), guardado.getNombre());
        }

        return guardado;
    }

    @Override
    public Usuario obtenerPorId(Long id) {
        return usuarioRepo.findById(id).orElse(null);
    }

    @Override
    public Usuario obtenerPorEmail(String email) {
        return usuarioRepo.findByEmail(email).orElse(null);
    }

    @Override
    public void eliminarPorId(Long id) {
        usuarioRepo.deleteById(id);
    }

    @Override
    public List<Usuario> listarPorRol(Long rolId) {
        return usuarioRepo.obtenerUsuariosPorRol(rolId);
    }

}
