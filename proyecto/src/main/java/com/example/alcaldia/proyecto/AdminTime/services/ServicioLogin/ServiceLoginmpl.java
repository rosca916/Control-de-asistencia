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
    public final RepositorioLogin repos;


    @Override
    public Login save(Login login) {
        return repos.save(login);
    }

    @Override
    public Optional<Login> finById(int id) {
        return repos.finById(id);
    }

    @Override
    public List<Login> findAll() {
        return repos.findAll();
    }

    @Override
    public void DeleteById(int id) {
        repos.DeleteById(id);

    }
}
