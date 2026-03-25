package com.example.alcaldia.proyecto.AdminTime.repositorios.RepositorioLogin;

import com.example.alcaldia.proyecto.AdminTime.clases.Login;

import java.util.List;
import java.util.Optional;

public interface RepositorioLogin {

    Login save(Login login);
    Optional<Login> finById(int id );
    List<Login> findAll();
    void DeleteById(int id);
}
