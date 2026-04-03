package com.example.alcaldia.proyecto.AdminTime.services.ServicioLogin;

import com.example.alcaldia.proyecto.AdminTime.clases.Login;
import com.example.alcaldia.proyecto.AdminTime.repositorios.RepositorioLogin.IRepositorioSecurity;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class IServicioLoginmlp implements UserDetailsService {

    private final IRepositorioSecurity security;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        System.out.println("buscando " + username);


        Login log = security.finId(username)
                .orElseThrow(()->(new UsernameNotFoundException("Usuario no encontrado")));

        System.out.println(log.getNombreUsuarios());
        System.out.println(log.getTipoRol());
        System.out.println(log.getContrasena());


        return User.withUsername(log.getNombreUsuarios())
                .password(log.getContrasena())
                .roles(log.getTipoRol())
                .build();
    }
}
