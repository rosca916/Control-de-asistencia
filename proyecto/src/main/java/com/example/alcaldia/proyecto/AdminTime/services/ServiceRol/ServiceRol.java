package com.example.alcaldia.proyecto.AdminTime.services.ServiceRol;

import com.example.alcaldia.proyecto.AdminTime.clases.Rol;

import java.util.List;
import java.util.Optional;

public interface ServiceRol  {
        Rol save (Rol rol);
        Optional<Rol> findById(int idRol);
        List<Rol> findAll();
        void deleteById(int idDelete);
}
