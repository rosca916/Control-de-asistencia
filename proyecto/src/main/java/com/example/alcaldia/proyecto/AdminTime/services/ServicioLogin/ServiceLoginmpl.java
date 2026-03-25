package com.example.alcaldia.proyecto.AdminTime.services.ServicioLogin;

import com.example.alcaldia.proyecto.AdminTime.clases.Login;

import com.example.alcaldia.proyecto.AdminTime.repositorios.RepositorioLogin.RepositorioLogin;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ServiceLoginmpl implements Servicelogin {
    public final RepositorioLogin repo;


    @Override
    public Login save(Login login) {
        return repo.save(login);
    }

    @Override
    public Optional<Login> finById(int id) {
        return repo.finById(id);
    }

    @Override
    public List<Login> findAll() {
        return repo.findAll();
    }

    @Override
    public void DeleteById(int id) {
        repo.DeleteById(id);

    }
}
