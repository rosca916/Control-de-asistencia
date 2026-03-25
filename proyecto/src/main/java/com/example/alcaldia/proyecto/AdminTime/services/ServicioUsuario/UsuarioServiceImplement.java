package com.example.alcaldia.proyecto.AdminTime.services.ServicioUsuario;

import com.example.alcaldia.proyecto.AdminTime.clases.Usuarios;
import com.example.alcaldia.proyecto.AdminTime.repositorios.RepositorioUsuario.RepositoryUsuariompl;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImplement implements ServiceUsuario {

    private final RepositoryUsuariompl repo ;

    @Override
    public Usuarios save(Usuarios user) {
        return repo.save(user);
    }

    @Override
    public Optional<Usuarios> findByid(int idUsuario) {
        return repo.findByid(idUsuario);
    }

    @Override
    public List<Usuarios> findAll() {
        return repo.findAll();
    }

    @Override
    public void deleteById(int idUser) {
        repo.deleteById(idUser);

    }
}
