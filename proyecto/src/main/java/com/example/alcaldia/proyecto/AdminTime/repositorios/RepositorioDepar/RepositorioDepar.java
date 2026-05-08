package com.example.alcaldia.proyecto.AdminTime.repositorios.RepositorioDepar;

import com.example.alcaldia.proyecto.AdminTime.clases.Departamentos;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface RepositorioDepar {

    Departamentos save (Departamentos depaer);
    Optional<Departamentos> findById(int id);
    List<Departamentos> findAll();
    void deleteById(int id);
    List<Map<String,Object>> list(int id);
}
