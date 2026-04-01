package com.example.alcaldia.proyecto.AdminTime.services.ServiceCargo;

import com.example.alcaldia.proyecto.AdminTime.clases.Cargos;

import java.util.List;
import java.util.Optional;

public interface ServiceCargo {
    Cargos save(Cargos cargo);
    Optional<Cargos> findByID(int id);
    List<Cargos> findAll();
    void deleteById(int id);
}
