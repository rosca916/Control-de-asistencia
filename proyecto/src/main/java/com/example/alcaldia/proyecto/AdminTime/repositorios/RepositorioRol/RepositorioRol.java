package com.example.alcaldia.proyecto.AdminTime.repositorios.RepositorioRol;

import com.example.alcaldia.proyecto.AdminTime.clases.Rol;

import java.util.List;
import java.util.Optional;

public interface RepositorioRol {

    Rol save (Rol rol);
    Optional<Rol> findById(int idRol);
    List<Rol> findAll();
    void deleteById(int idDelete);
}
