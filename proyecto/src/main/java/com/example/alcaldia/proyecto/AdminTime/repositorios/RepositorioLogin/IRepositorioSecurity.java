package com.example.alcaldia.proyecto.AdminTime.repositorios.RepositorioLogin;

import com.example.alcaldia.proyecto.AdminTime.clases.Login;

import java.util.Optional;

public interface IRepositorioSecurity {

    Optional<Login> finId(String nombre);
}
