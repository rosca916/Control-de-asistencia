package com.example.alcaldia.proyecto.AdminTime.services.ServicioLogin;

import com.example.alcaldia.proyecto.AdminTime.clases.Login;

import java.util.List;
import java.util.Optional;

public interface Servicelogin {
    Login save(Login login);
    Optional<Login> finById(int id );
    List<Login> findAll();
    void DeleteById(int id);
}
