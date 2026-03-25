package com.example.alcaldia.proyecto.AdminTime.services.ServiceRol;

import com.example.alcaldia.proyecto.AdminTime.clases.Rol;
import com.example.alcaldia.proyecto.AdminTime.repositorios.RepositorioRol.RepositorioRol;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ServiceRolmpl implements ServiceRol {

    private final RepositorioRol servi;

    @Override
    public Rol save(Rol rol) {
        return servi.save(rol);
    }

    @Override
    public Optional<Rol> findById(int idRol) {
        return servi.findById(idRol);
    }

    @Override
    public List<Rol> findAll() {
        return servi.findAll();
    }

    @Override
    public void deleteById(int idDelete) {
        servi.deleteById(idDelete);
    }
}
