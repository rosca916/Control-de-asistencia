package com.example.alcaldia.proyecto.AdminTime.repositorios.RepositoriosCargo;

import com.example.alcaldia.proyecto.AdminTime.clases.Cargos;

import java.util.List;
import java.util.Optional;

public interface RepositorioCargo {

    Cargos save(Cargos cargo);
    Optional<Cargos> findByID(int id);
    List<Cargos> findAll();
    void deleteById(int id);
}
