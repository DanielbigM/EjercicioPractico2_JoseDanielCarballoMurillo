package com.medicare.app.config;

import com.medicare.app.domain.Usuario;
import com.medicare.app.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UsuarioRepository usuarioRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        List<Usuario> usuarios = usuarioRepo.findAll();
        for (Usuario u : usuarios) {
            u.setPassword(passwordEncoder.encode("12345"));
            u.setActivo(true);
            usuarioRepo.save(u);
        }
        System.out.println("=================================================");
        System.out.println(">>> CONTRASEÑAS ACTUALIZADAS A '12345' CON ÉXITO <<<");
        System.out.println("=================================================");
    }
}
