package com.medicare.app.config;

import com.medicare.app.domain.Usuario;
import com.medicare.app.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UsuarioRepository usuarioRepo;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Usuario user = usuarioRepo.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado con email: " + email));

        String nombreRol = "ROLE_" + user.getRol().getNombre();
        boolean estaActivo = user.getActivo() != null && user.getActivo();

        return new User(
                user.getEmail(),
                user.getPassword(),
                estaActivo,
                true, true, true,
                Collections.singletonList(new SimpleGrantedAuthority(nombreRol))
        );
    }
}
